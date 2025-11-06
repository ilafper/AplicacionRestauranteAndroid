package com.aulaestudio.aplicacionrestaurante

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import retrofit2.Call
import android.widget.Spinner
import android.widget.ArrayAdapter
class mesa1Fragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflas el layout del fragment
        val view = inflater.inflate(R.layout.fragment_mesa1, container, false)
        //lista de menus que hay

        val listamenus= arrayOf(

            Menu(1,"menu1",12.99,"pizza"),
            Menu(2,"menu2",6.00,"lasaña"),
            Menu(3,"menu3",22.55,"sexos")

        )

        //llamar al campo de las opciones del rango.
        val menusOpcion = view.findViewById<Spinner>(R.id.menus)


        //array con las opciones a mostrar en el formu

        val adaptador = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            listamenus.map { it.nombre } // Solo los nombres se muestran en el Spinner
        )

        //estilo por defecto de android studio para las opciones
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        //basicamente le dice que use las opciones que definimos
        menusOpcion.adapter = adaptador


        // Buscas los elementos de la pestaña de mesa
        val botonPedir= view.findViewById<Button>(R.id.btnPedidoM1)


        //cantidad de menus.

        val cantidadMenus = view.findViewById<EditText>(R.id.cantMenus)


        botonPedir.setOnClickListener {
            val indiceSeleccionado = menusOpcion.selectedItemPosition
            val menuSeleccionado = listamenus[indiceSeleccionado]
            val cantM= cantidadMenus.text.toString().toIntOrNull() ?: 1
            val idMesa = "mesa1"
            val estado = "pendiente"
            val menuEscogido = menuSeleccionado


            Log.d("Mesa1Pedido", "idmesa: $idMesa, Menu: $menuEscogido, estado: $estado")

            enviarPedido(idMesa, menuEscogido,estado,cantM)
        }

        return view
    }



    private fun enviarPedido(idMESA: String, menuEscogido: Menu , estado: String, cantM: Int) {
        val pedido = NuevoPedido(idMESA,menuEscogido,estado, cantM)
        Log.d("pedidoEnviado", "Enviando JSON: $pedido")

        RetrofitClient.instance.crearPedido(pedido).enqueue(object : retrofit2.Callback<NuevoPedido> {
            override fun onResponse(call: retrofit2.Call<NuevoPedido>, response: retrofit2.Response<NuevoPedido>) {

                Toast.makeText(
                    requireContext(),
                    if (response.isSuccessful) "Pedido enviado" else " NONONONONO (${response.code()})",
                    Toast.LENGTH_SHORT
                ).show()

            }

            override fun onFailure(call: retrofit2.Call<NuevoPedido>, t: Throwable) {
                Toast.makeText(requireContext(), " NONONONONONOCREA: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }


}
