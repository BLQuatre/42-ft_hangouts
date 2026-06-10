package fr.clems.hangouts.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import fr.clems.hangouts.HangoutsApplication
import fr.clems.hangouts.data.Contact
import fr.clems.hangouts.databinding.FragmentAddEditContactBinding
import fr.clems.hangouts.viewmodel.ContactViewModel
import fr.clems.hangouts.viewmodel.ContactViewModelFactory
import kotlinx.coroutines.launch

class AddEditContactFragment : Fragment() {

    private var _binding: FragmentAddEditContactBinding? = null
    private val binding get() = _binding!!

    private val args: AddEditContactFragmentArgs by navArgs()

    private val viewModel: ContactViewModel by viewModels {
        ContactViewModelFactory((requireActivity().application as HangoutsApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddEditContactBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (args.contactId != -1) {
            lifecycleScope.launch {
                val contact = viewModel.getContactById(args.contactId)
                contact?.let {
                    binding.editFirstName.setText(it.firstName)
                    binding.editLastName.setText(it.lastName)
                    binding.editCompany.setText(it.company)
                    binding.editPhone.setText(it.phone)
                    binding.editEmail.setText(it.email)
                    binding.editBirthday.setText(it.birthday)
                    binding.editNotes.setText(it.notes)
                }
            }
        }

        binding.btnSave.setOnClickListener {
            saveContact()
        }
    }

    private fun saveContact() {
        val firstName = binding.editFirstName.text.toString()
        val lastName = binding.editLastName.text.toString()
        val company = binding.editCompany.text.toString()
        val phone = binding.editPhone.text.toString()
        val email = binding.editEmail.text.toString()
        val birthday = binding.editBirthday.text.toString()
        val notes = binding.editNotes.text.toString()

        if (firstName.isBlank() || phone.isBlank()) {
            Toast.makeText(requireContext(), "First name and Phone are required", Toast.LENGTH_SHORT).show()
            return
        }

        val contact = Contact(
            id = if (args.contactId == -1) 0 else args.contactId,
            firstName = firstName,
            lastName = lastName,
            company = company,
            phone = phone,
            email = email,
            birthday = birthday,
            notes = notes
        )

        if (args.contactId == -1) {
            viewModel.insert(contact)
        } else {
            viewModel.update(contact)
        }

        findNavController().popBackStack()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
