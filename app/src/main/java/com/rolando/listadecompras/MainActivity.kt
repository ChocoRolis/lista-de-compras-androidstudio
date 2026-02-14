package com.rolando.listadecompras

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var shopList:ArrayList<String>
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnAdd = findViewById<Button>(R.id.btn_insertar)
        val btnDelete = findViewById<Button>(R.id.btn_eliminar_ultimo)
        val txtProduto = findViewById<EditText>(R.id.txt_produto)
        val listView = findViewById<ListView>(R.id.list_view_produtos)

        shopList = ArrayList()
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, shopList)
        listView.adapter = adapter
        btnAdd.setOnClickListener {
            val produto = txtProduto.text.toString()
            if (produto.isNotEmpty()) {
                shopList.add(produto)
                adapter.notifyDataSetChanged()
                txtProduto.text.clear()
            } else {
                Toast.makeText(this, "Por favor, ingrese un producto", Toast.LENGTH_SHORT).show()
            }
        }

        btnDelete.setOnClickListener {
            if (shopList.isNotEmpty()) {
                shopList.removeAt(shopList.size - 1)
                adapter.notifyDataSetChanged()
            } else {
                Toast.makeText(this, "La lista de compras está vacía", Toast.LENGTH_SHORT).show()
            }
        }

        listView.setOnItemClickListener { _, _, position, _ ->
            AlertDialog.Builder(this)
                .setTitle("que quiere hacer?")
                .setPositiveButton("editar") { _, _ ->
                    val editText = EditText(this)
                    editText.setText(shopList[position])
                    AlertDialog.Builder(this)
                        .setTitle("editar producto")
                        .setView(editText)
                        .setPositiveButton("guardar") { _, _ ->
                            shopList[position] = editText.text.toString()
                            adapter.notifyDataSetChanged()
                        }
                        .setNegativeButton("cancelar", null)
                        .show()
                }
                .setNegativeButton("eliminar") { _, _ ->
                    shopList.removeAt(position)
                    adapter.notifyDataSetChanged()
                    Toast.makeText(this, "producto eliminado", Toast.LENGTH_SHORT).show()
                }
                .setNeutralButton("cancelar", null)
                .show()
        }

    }
}