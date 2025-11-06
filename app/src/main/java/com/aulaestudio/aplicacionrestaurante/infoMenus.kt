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
import retrofit2.Callback
import retrofit2.Response

class infoMenus : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_menus, container, false)
    }

}
