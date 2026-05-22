package com.nodocivico.app.ui.report

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.nodocivico.app.data.model.ReportEntity
import com.nodocivico.app.databinding.FragmentReportFormBinding

class ReportFormFragment : Fragment() {

    private var _binding: FragmentReportFormBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: ReportViewModel
    private var editReportId: Int = -1

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentReportFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[ReportViewModel::class.java]
        editReportId = arguments?.getInt("reportId", -1) ?: -1

        val categories = listOf("Alumbrado", "Aseo", "Servicios", "Vías", "Seguridad", "Otro")
        val catAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, categories)
        catAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCategory.adapter = catAdapter

        val priorities = listOf("Baja", "Media", "Alta")
        val prioAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, priorities)
        prioAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerPriority.adapter = prioAdapter

        if (editReportId != -1) {
            viewModel.getReportById(editReportId).observe(viewLifecycleOwner) { report ->
                report?.let {
                    binding.etTitle.setText(it.title)
                    binding.etDescription.setText(it.description)
                    binding.etLocation.setText(it.location)
                    val catIndex = categories.indexOf(it.category)
                    if (catIndex >= 0) binding.spinnerCategory.setSelection(catIndex)
                    binding.spinnerPriority.setSelection(it.priority - 1)
                }
            }
        }

        binding.btnSave.setOnClickListener { saveReport(false) }
        binding.btnSaveOffline.setOnClickListener { saveReport(true) }
    }

    private fun saveReport(isOffline: Boolean) {
        val title = binding.etTitle.text.toString().trim()
        val description = binding.etDescription.text.toString().trim()
        val location = binding.etLocation.text.toString().trim()
        val category = binding.spinnerCategory.selectedItem.toString()
        val priority = binding.spinnerPriority.selectedItemPosition + 1

        if (title.isEmpty()) {
            binding.tvError.text = "El título es obligatorio"
            binding.tvError.visibility = View.VISIBLE
            return
        }
        if (description.isEmpty()) {
            binding.tvError.text = "La descripción es obligatoria"
            binding.tvError.visibility = View.VISIBLE
            return
        }

        binding.tvError.visibility = View.GONE

        val report = ReportEntity(
            id = if (editReportId != -1) editReportId else 0,
            title = title,
            description = description,
            category = category,
            priority = priority,
            location = location,
            status = "PENDING",
            isSynced = !isOffline
        )

        if (editReportId != -1) viewModel.update(report)
        else viewModel.insert(report)

        findNavController().popBackStack()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}