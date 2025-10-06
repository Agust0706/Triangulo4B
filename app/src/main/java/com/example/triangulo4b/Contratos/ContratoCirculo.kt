package com.example.triangulo4b.Contratos

interface ContratoCirculo {
    interface Modelo{
        fun area(radio: Float): Float
        fun perimetro(radio: Float): Float
        fun valida(radio: Float): Boolean
    }

    interface Vista{
        fun showAreaCir(area: Float)
        fun showPerimetroCir(perimetro: Float)
        fun showErrorCir(msg: String)
    }

    interface Presentador{
        fun area(radio: Float)
        fun perimetro(radio: Float)
    }
}