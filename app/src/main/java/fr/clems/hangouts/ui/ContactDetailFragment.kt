package fr.clems.hangouts.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import fr.clems.hangouts.HangoutsApplication
import fr.clems.hangouts.databinding.FragmentContactDetailBinding
import fr.clems.hangouts.viewmodel.ContactViewModel
import fr.clems.hangouts.viewmodel.ContactViewModelFactory
import kotlinx.coroutines.launch

class ContactDetailFragment : Fragment() {

    private var _binding: FragmentContactDetailBinding? = null
    private val binding get() = _binding!!

    private val args: ContactDetailFragmentArgs by navArgs()

    private val viewModel: ContactViewModel by viewModels {
        ContactViewModelFactory((requireActivity().application as HangoutsApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentContactDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        lifecycleScope.launch {
            val contact = viewModel.getContactById(args.contactId)
            contact?.let {
                binding.detailAvatar.text = it.firstName.firstOrNull()?.uppercase() ?: "?"
                binding.detailName.text = "${it.firstName} ${it.lastName}"
                binding.detailCompany.text = it.company
                binding.detailPhone.text = it.phone
                binding.detailEmail.text = it.email
                binding.detailBirthday.text = it.birthday
                binding.detailNotes.text = it.notes

                binding.btnEdit.setOnClickListener {
                    val action = ContactDetailFragmentDirections.actionContactDetailFragmentToAddEditContactFragment(  "Edit Contact", contact.id)
                    findNavController().navigate(action)
                }

                binding.btnDelete.setOnClickListener {
                    viewModel.delete(contact)
                    findNavController().popBackStack()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
