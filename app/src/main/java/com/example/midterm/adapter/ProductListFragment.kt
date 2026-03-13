package com.example.midterm.adapter

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.midterm.R
import com.example.midterm.databinding.FragmentProductListBinding
import com.example.midterm.model.Product

class ProductListFragment : Fragment() {

    private var _binding: FragmentProductListBinding? = null
    private val binding get() = _binding!!

    private val products = listOf(
        Product("Phone", 500, "Телефоны с хорошей камерой только у нас, успейте забрать их по выгодной цене!"),
        Product("Laptop", 1200, "ноутбуки"),
        Product("Headphones", 150, "Наушники"),
        Product("Keyboard", 80, "Клавиатура")
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProductListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = ProductAdapter { product ->

            val bundle = Bundle().apply {
                putString("name", product.name)
                putInt("price", product.price)
                putString("description", product.description)
            }
            findNavController().navigate(R.id.action_productList_to_productDetail, bundle)
        }

        binding.recyclerView.adapter = adapter
        adapter.submitList(products)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}