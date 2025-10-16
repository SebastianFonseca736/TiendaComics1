package com.example.tiendacomics.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.navigation.fragment.findNavController
import androidx.navigation.navOptions
import com.example.tiendacomics.R
import com.example.tiendacomics.data.repository.ComicsRepository
import com.example.tiendacomics.databinding.FragmentHomeBinding
import kotlinx.coroutines.launch
import com.example.tiendacomics.data.model.Comic

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val repository = ComicsRepository()
    private lateinit var comicsAdapter: ComicsAdapter

    private var allComics: List<Comic> = emptyList()




    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        loadComics()
        setupSearchButton()

        binding.btnLogout.setOnClickListener {
            Toast.makeText(requireContext(), "Sesión cerrada", Toast.LENGTH_SHORT).show()
            val navController = findNavController()
            navController.navigate(
                R.id.loginFragment, // o una acción si la tienes definida
                null,
                navOptions {
                    popUpTo(navController.graph.startDestinationId) { inclusive = true }
                }
            )
        }
    }

    private fun setupRecyclerView() {
        if (!::comicsAdapter.isInitialized) {
            comicsAdapter = ComicsAdapter(emptyList())
        }
        binding.recyclerViewComics.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = comicsAdapter
        }
    }

    private fun loadComics() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val response = repository.getComics()
                // Evita interactuar con la vista si ya no existe
                if (!isAdded || _binding == null) return@launch

                if (response.isSuccessful) {
                    val comicsList = response.body().orEmpty()
                    comicsAdapter.updateData(comicsList)
                } else {
                    context?.let {
                        Toast.makeText(it, "Error al cargar cómics", Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (e: Exception) {
                context?.let {
                    Toast.makeText(it, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }



    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setupSearchButton() {
        binding.btnBuscar.setOnClickListener {
        }
    }




}