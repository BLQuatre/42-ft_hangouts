package fr.clems.hangouts.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import fr.clems.hangouts.HangoutsApplication
import fr.clems.hangouts.R
import fr.clems.hangouts.databinding.FragmentContactListBinding
import fr.clems.hangouts.viewmodel.ContactViewModel
import fr.clems.hangouts.viewmodel.ContactViewModelFactory

class ContactListFragment : Fragment() {

    private var _binding: FragmentContactListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ContactViewModel by viewModels {
        ContactViewModelFactory((requireActivity().application as HangoutsApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentContactListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = ContactAdapter { contact ->
            val action = ContactListFragmentDirections.actionContactListFragmentToContactDetailFragment(contact.id)
            findNavController().navigate(action)
        }

        binding.recyclerView.apply {
            this.adapter = adapter
            layoutManager = LinearLayoutManager(requireContext())
        }

        viewModel.allContacts.observe(viewLifecycleOwner) { contacts ->
            adapter.submitList(contacts)
        }

        binding.fabAdd.setOnClickListener {
            val action = ContactListFragmentDirections.actionContactListFragmentToAddEditContactFragment("Add Contact", -1)
            findNavController().navigate(action)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
