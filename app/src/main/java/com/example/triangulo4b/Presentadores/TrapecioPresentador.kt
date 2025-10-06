package com.example.triangulo4b.Presentadores

import com.example.triangulo4b.Contratos.ContratoCirculo
import com.example.triangulo4b.Contratos.ContratoTrapecio
import com.example.triangulo4b.Modelos.TrapecioModelo

class TrapecioPresentador(private val vista: ContratoTrapecio.Vista): ContratoTrapecio.Presentador {

    private val modelo = TrapecioModelo()

    override fun area(baseMayor: Float, baseMenor: Float, altura: Float) {
        if(modelo.valida(baseMayor, baseMenor, altura, 1f,1f))
            vista.showAreaTrap(modelo.area(baseMayor, baseMenor, altura))
        else
            vista.showErrorTrap("Datos no válidos")
    }

    override fun perimetro(baseMayor: Float, baseMenor: Float, lado1: Float, lado2: Float) {
        if(modelo.valida(baseMayor, baseMenor, 1f, lado1, lado2))
            vista.showPerimetroTrap(modelo.perimetro(baseMayor, baseMenor, lado1, lado2))
        else
            vista.showErrorTrap("Datos no válidos")
    }
}