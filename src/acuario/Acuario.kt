package acuario

import kotlin.math.PI

// Clase base abierta (heredable)
open class Acuario(
    open var largo: Int = 100,
    open var ancho: Int = 20,
    open var alto: Int = 40
) {
    // Propiedad volumen con getter y setter
    open var volumen: Int
        get() = ancho * alto * largo / 1000
        set(valor) {
            alto = (valor * 1000) / (ancho * largo)
        }

    // Nueva propiedad forma
    open val forma: String = "rectángulo"

    // Nueva propiedad agua (90% del volumen)
    open var agua: Double = 0.0
        get() = volumen * 0.9

    // Constructor alternativo para calcular tamaño con peces
    constructor(numeroDePeces: Int) : this() {
        val tanque = numeroDePeces * 2000 * 1.1
        alto = (tanque / (largo * ancho)).toInt()
    }

    // Método de impresión
    open fun imprimirTamano() {
        println("Forma: $forma")
        println("Ancho: $ancho cm, Largo: $largo cm, Alto: $alto cm")
        println("Volumen: $volumen l Agua: $agua l (${agua / volumen * 100.0}% lleno)")
    }
}

// Subclase TanqueTorre (cilíndrico)
class TanqueTorre(
    override var alto: Int,
    var diametro: Int
) : Acuario(alto = alto, ancho = diametro, largo = diametro) {

    // Sobrescribir volumen usando fórmula de cilindro
    override var volumen: Int
        get() = (ancho / 2 * largo / 2 * alto / 1000 * PI).toInt()
        set(valor) {
            alto = ((valor * 1000 / PI) / (ancho / 2 * largo / 2)).toInt()
        }

    // Agua = 80% del volumen
    override var agua: Double = volumen * 0.8

    // Forma sobrescrita
    override val forma = "cilindro"
}
