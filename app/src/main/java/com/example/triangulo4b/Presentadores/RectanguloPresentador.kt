package com.example.triangulo4b.Presentadores
import com.example.triangulo4b.Contratos.ContratoRectangulo
import com.example.triangulo4b.Modelos.RectanguloModelo

class RectanguloPresentador(private val vista: ContratoRectangulo.Vista): ContratoRectangulo.Presentador {

    private val modelo = RectanguloModelo()

    override fun area(base: Float, altura: Float) {
        if(modelo.valida(base, altura))
            vista.showAreaRect(modelo.area(base, altura))
        else
            vista.showErrorRect("Base o altura no válidas")
    }

    override fun perimetro(base: Float, altura: Float) {
        if(modelo.valida(base, altura))
            vista.showPerimetroRect(modelo.perimetro(base, altura))
        else
            vista.showErrorRect("Base o altura no válidas")
    }
}