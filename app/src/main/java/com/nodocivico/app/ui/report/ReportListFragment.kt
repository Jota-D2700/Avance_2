package com.nodocivico.app.ui.report

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.nodocivico.app.R
import com.nodocivico.app.databinding.FragmentReportListBinding

class ReportListFragment : Fragment() {

    private var _binding: FragmentReportListBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: ReportViewModel
    private lateinit var adapter: ReportAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentReportListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[ReportViewModel::class.java]

        adapter = ReportAdapter { report ->
            val bundle = Bundle()
            bundle.putInt("reportId", report.id)
            findNavController().navigate(R.id.action_reportList_to_reportDetail, bundle)
        }

        binding.recyclerReports.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerReports.adapter = adapter

        viewModel.allReports.observe(viewLifecycleOwner) { reports ->
            adapter.submitList(reports)
            binding.tvEmpty.visibility = if (reports.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.fabNewReport.setOnClickListener {
            findNavController().navigate(R.id.action_reportList_to_reportForm)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}