package com.example.triangulo4b.Contratos

interface ContratoTrapecio {
    interface Modelo{
        fun area(baseMayor: Float, baseMenor: Float, altura: Float): Float
        fun perimetro(baseMayor: Float, baseMenor: Float, lado1: Float, lado2: Float): Float
        fun valida(baseMayor: Float, baseMenor: Float, altura: Float, lado1: Float, lado2: Float): Boolean
    }

    interface Vista{
        fun showAreaTrap(area: Float)
        fun showPerimetroTrap(perimetro: Float)
        fun showErrorTrap(msg: String)
    }

    interface Presentador{
        fun area(baseMayor: Float, baseMenor: Float, altura: Float)
        fun perimetro(baseMayor: Float, baseMenor: Float, lado1: Float, lado2: Float)
    }
}