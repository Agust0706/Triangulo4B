package com.example.triangulo4b.Presentadores

import com.example.triangulo4b.Contratos.ContratoCirculo
import com.example.triangulo4b.Modelos.CirculoModelo

class CirculoPresentador(private val vista: ContratoCirculo.Vista): ContratoCirculo.Presentador {

    private val modelo = CirculoModelo()

    override fun area(radio: Float) {
        if(modelo.valida(radio))
            vista.showAreaCir(modelo.area(radio))
        else
            vista.showErrorCir("Radio no válido")
    }

    override fun perimetro(radio: Float) {
        if(modelo.valida(radio))
            vista.showPerimetroCir(modelo.perimetro(radio))
        else
            vista.showErrorCir("Radio no válido")
    }
}