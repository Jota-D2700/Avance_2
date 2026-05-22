package com.nodocivico.app.ui.report

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.nodocivico.app.R
import com.nodocivico.app.databinding.FragmentReportDetailBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ReportDetailFragment : Fragment() {

    private var _binding: FragmentReportDetailBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: ReportViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentReportDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[ReportViewModel::class.java]
        val reportId = arguments?.getInt("reportId", -1) ?: -1

        if (reportId != -1) {
            viewModel.getReportById(reportId).observe(viewLifecycleOwner) { report ->
                report?.let {
                    binding.tvDetailTitle.text = it.title
                    binding.tvDetailStatus.text = it.status
                    binding.tvDetailCategory.text = it.category
                    binding.tvDetailDescription.text = it.description
                    binding.tvDetailLocation.text = it.location
                    binding.tvDetailDate.text = SimpleDateFormat(
                        "dd/MM/yyyy HH:mm", Locale.getDefault()
                    ).format(Date(it.createdAt))

                    binding.btnEdit.setOnClickListener { _ ->
                        val bundle = Bundle()
                        bundle.putInt("reportId", it.id)
                        findNavController().navigate(
                            R.id.action_reportDetail_to_reportForm, bundle
                        )
                    }

                    binding.btnDelete.setOnClickListener { _ ->
                        viewModel.deleteById(it.id)
                        findNavController().popBackStack()
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}