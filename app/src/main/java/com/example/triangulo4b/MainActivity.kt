package com.example.triangulo4b

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.triangulo4b.Contratos.*
import com.example.triangulo4b.Presentadores.*


class MainActivity : AppCompatActivity(),
    ContratoTriangulo.Vista,
    ContratoRectangulo.Vista,
    ContratoCirculo.Vista,
    ContratoTrapecio.Vista {


    private lateinit var txvResTri: TextView
    private lateinit var txvResRect: TextView
    private lateinit var txvResCir: TextView
    private lateinit var txvResTrap: TextView


    private lateinit var presentadorTri: TrianguloPresentador
    private lateinit var presentadorRect: RectanguloPresentador
    private lateinit var presentadorCir: CirculoPresentador
    private lateinit var presentadorTrap: TrapecioPresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        presentadorTri = TrianguloPresentador(this)
        presentadorRect = RectanguloPresentador(this)
        presentadorCir = CirculoPresentador(this)
        presentadorTrap = TrapecioPresentador(this)


        txvResTri = findViewById(R.id.txvResultadoTri)
        txvResRect = findViewById(R.id.txvResultadoRect)
        txvResCir = findViewById(R.id.txvResultadoCir)
        txvResTrap = findViewById(R.id.txvResultadoTrap)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.scrollMain)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val txtl1 = findViewById<EditText>(R.id.edtl1)
        val txtl2 = findViewById<EditText>(R.id.edtl2)
        val txtl3 = findViewById<EditText>(R.id.edtl3)
        val btnArea = findViewById<Button>(R.id.btnArea)
        val btnPerimetro = findViewById<Button>(R.id.btnPerimetro)
        val btnTipo = findViewById<Button>(R.id.btnTipo)

        btnArea.setOnClickListener {
            val l1 = txtl1.text.toString().toFloatOrNull()
            val l2 = txtl2.text.toString().toFloatOrNull()
            val l3 = txtl3.text.toString().toFloatOrNull()
            if (l1 != null && l2 != null && l3 != null) presentadorTri.area(l1, l2, l3)
        }
        btnPerimetro.setOnClickListener {
            val l1 = txtl1.text.toString().toFloatOrNull()
            val l2 = txtl2.text.toString().toFloatOrNull()
            val l3 = txtl3.text.toString().toFloatOrNull()
            if (l1 != null && l2 != null && l3 != null) presentadorTri.perimetro(l1, l2, l3)
        }
        btnTipo.setOnClickListener {
            val l1 = txtl1.text.toString().toFloatOrNull()
            val l2 = txtl2.text.toString().toFloatOrNull()
            val l3 = txtl3.text.toString().toFloatOrNull()
            if (l1 != null && l2 != null && l3 != null) presentadorTri.tipo(l1, l2, l3)
        }


        val edtBaseRect = findViewById<EditText>(R.id.edtBaseRect)
        val edtAlturaRect = findViewById<EditText>(R.id.edtAlturaRect)
        val btnAreaRect = findViewById<Button>(R.id.btnAreaRect)
        val btnPerimetroRect = findViewById<Button>(R.id.btnPerimetroRect)

        btnAreaRect.setOnClickListener {
            val base = edtBaseRect.text.toString().toFloatOrNull()
            val altura = edtAlturaRect.text.toString().toFloatOrNull()
            if (base != null && altura != null) presentadorRect.area(base, altura)
        }
        btnPerimetroRect.setOnClickListener {
            val base = edtBaseRect.text.toString().toFloatOrNull()
            val altura = edtAlturaRect.text.toString().toFloatOrNull()
            if (base != null && altura != null) presentadorRect.perimetro(base, altura)
        }


        val edtRadio = findViewById<EditText>(R.id.edtRadio)
        val btnAreaCir = findViewById<Button>(R.id.btnAreaCir)
        val btnPerimetroCir = findViewById<Button>(R.id.btnPerimetroCir)

        btnAreaCir.setOnClickListener {
            val radio = edtRadio.text.toString().toFloatOrNull()
            if (radio != null) presentadorCir.area(radio)
        }
        btnPerimetroCir.setOnClickListener {
            val radio = edtRadio.text.toString().toFloatOrNull()
            if (radio != null) presentadorCir.perimetro(radio)
        }


        val edtBMayor = findViewById<EditText>(R.id.edtBMayor)
        val edtBMenor = findViewById<EditText>(R.id.edtBMenor)
        val edtAlturaTrap = findViewById<EditText>(R.id.edtAlturaTrap)
        val edtL1Trap = findViewById<EditText>(R.id.edtL1Trap)
        val edtL2Trap = findViewById<EditText>(R.id.edtL2Trap)
        val btnAreaTrap = findViewById<Button>(R.id.btnAreaTrap)
        val btnPerimetroTrap = findViewById<Button>(R.id.btnPerimetroTrap)

        btnAreaTrap.setOnClickListener {
            val bMay = edtBMayor.text.toString().toFloatOrNull()
            val bMen = edtBMenor.text.toString().toFloatOrNull()
            val h = edtAlturaTrap.text.toString().toFloatOrNull()
            if (bMay != null && bMen != null && h != null) presentadorTrap.area(bMay, bMen, h)
        }
        btnPerimetroTrap.setOnClickListener {
            val bMay = edtBMayor.text.toString().toFloatOrNull()
            val bMen = edtBMenor.text.toString().toFloatOrNull()
            val l1 = edtL1Trap.text.toString().toFloatOrNull()
            val l2 = edtL2Trap.text.toString().toFloatOrNull()
            if (bMay != null && bMen != null && l1 != null && l2 != null) presentadorTrap.perimetro(bMay, bMen, l1, l2)
        }
    }


    override fun showArea(area: Float) {
        txvResTri.text = "Área: $area"
    }
    override fun showPerimetro(perimetro: Float) {
        txvResTri.text = "Perímetro: $perimetro"
    }
    override fun showTipo(tipo: String) {
        txvResTri.text = "Tipo: $tipo"
    }
    override fun showError(msg: String) {
        txvResTri.text = msg
    }


    override fun showAreaRect(area: Float) {
        txvResRect.text = "Área: $area"
    }
    override fun showPerimetroRect(perimetro: Float) {
        txvResRect.text = "Perímetro: $perimetro"
    }
    override fun showErrorRect(msg: String) {
        txvResRect.text = msg
    }


    override fun showAreaCir(area: Float) {
        txvResCir.text = "Área: $area"
    }
    override fun showPerimetroCir(perimetro: Float) {
        txvResCir.text = "Perímetro: $perimetro"
    }
    override fun showErrorCir(msg: String) {
        txvResCir.text = msg
    }


    override fun showAreaTrap(area: Float) {
        txvResTrap.text = "Área: $area"
    }
    override fun showPerimetroTrap(perimetro: Float) {
        txvResTrap.text = "Perímetro: $perimetro"
    }
    override fun showErrorTrap(msg: String) {
        txvResTrap.text = msg
    }
}
