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

            Menu(1, "Menú Italiano", 12.99, "Pizza Margarita con refresco"),
            Menu(2, "Menú Casero", 10.50, "Lasaña de carne con pan de ajo"),
            Menu(3, "Menú Vegetariano", 9.75, "Ensalada César y agua mineral"),
            Menu(4, "Menú Infantil", 7.99, "Hamburguesa pequeña con patatas y zumo")

        )


        //llamar al campo de las opciones del rango.
        val menusOpcion = view.findViewById<Spinner>(R.id.menus)


        //array con las opciones a mostrar en el formu

        val adaptadorBebidas = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            listamenus.map { it.nombre } // Solo los nombres se muestran en el Spinner
        )

        //estilo por defecto de android studio para las opciones
        adaptadorBebidas.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        //basicamente le dice que use las opciones que definimos
        menusOpcion.adapter = adaptadorBebidas

        //-------------------------------------------------------------------------//
        val listabebidas= arrayOf(

            Bebidas(1,"cola",1.00),
            Bebidas(2,"fanta",2.99),
            Bebidas(3,"nesttie",1.99)

        )




        //llamar al campo de las opciones del rango.
        val bebidasOpcion = view.findViewById<Spinner>(R.id.bebidas)


        //array con las opciones a mostrar en el formu

        val adaptador2 = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            listabebidas.map { it.nombreBeb } // Solo los nombres se muestran en el Spinner
        )

        //estilo por defecto de android studio para las opciones
        adaptador2.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        //basicamente le dice que use las opciones que definimos
        bebidasOpcion.adapter = adaptador2








        // Buscas los elementos de la pestaña de mesa
        val botonPedir= view.findViewById<Button>(R.id.btnPedidoM1)



        //cantidad de menus.
        val cantidadMenus = view.findViewById<EditText>(R.id.cantMenus)
        val cantidadBebidas = view.findViewById<EditText>(R.id.cantBebidas)


        botonPedir.setOnClickListener {
            val indiceSeleccionado = menusOpcion.selectedItemPosition
            val indiceSeleccionadoBebida = bebidasOpcion.selectedItemPosition
            val menuSeleccionado = listamenus[indiceSeleccionado]
            val bebidaSelecionada= listabebidas[indiceSeleccionadoBebida]


            val cantM= cantidadMenus.text.toString().toIntOrNull() ?: 1
            val cantB= cantidadBebidas.text.toString().toIntOrNull() ?: 1
            val idMesa = "mesa1"
            val estado = "pendiente"
            val menuEscogido = menuSeleccionado
            val bebidaEscogida= bebidaSelecionada



            Log.d("Mesa1Pedido", "idmesa: $idMesa, Menu: $menuEscogido, estado: $estado")

            enviarPedido(idMesa, menuEscogido,estado,cantM, bebidaEscogida, cantB)
            // Bloqueamos los elementos

            menusOpcion.isEnabled = false
            bebidasOpcion.isEnabled = false
            cantidadMenus.isEnabled = false
            cantidadBebidas.isEnabled = false
            botonPedir.isEnabled = false

            // Cambiamos el texto del botón
            botonPedir.text = "Mesa Reservada"
        }

        return view
    }



    private fun enviarPedido(idMESA: String, menuEscogido: Menu , estado: String, cantM: Int, Bebida: Bebidas, cantB: Int ) {
        val pedido = NuevoPedido(idMESA,menuEscogido,estado, cantM,Bebida, cantB)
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
