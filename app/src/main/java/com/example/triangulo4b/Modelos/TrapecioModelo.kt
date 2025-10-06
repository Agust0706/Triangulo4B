package com.example.triangulo4b.Modelos

import com.example.triangulo4b.Contratos.ContratoTrapecio

class TrapecioModelo: ContratoTrapecio.Modelo {
    override fun area(baseMayor: Float, baseMenor: Float, altura: Float): Float
    {
        return ((baseMayor + baseMenor) * altura) / 2
    }

    override fun perimetro(baseMayor: Float, baseMenor: Float, lado1: Float, lado2: Float): Float {

        return baseMayor + baseMenor + lado1 + lado2
    }

    override fun valida(baseMayor: Float, baseMenor: Float, altura: Float, lado1: Float, lado2: Float): Boolean {
        return baseMayor>0 && baseMenor>0 && altura>0 && lado1>0 && lado2>0
    }
}