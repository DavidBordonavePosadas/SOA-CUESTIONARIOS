//
// Este archivo ha sido generado por Eclipse Implementation of JAXB v3.0.0 
// Visite https://eclipse-ee4j.github.io/jaxb-ri 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2025.11.14 a las 07:08:34 PM CST 
//


package com.example.cuestionario;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para AnswerType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="AnswerType"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="id_respuesta" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="texto_respuesta" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="fecha_registrada" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="id_pregunta" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="id_usuario" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "AnswerType", propOrder = {
    "idRespuesta",
    "textoRespuesta",
    "fechaRegistrada",
    "idPregunta",
    "idUsuario"
})
public class AnswerType {

    @XmlElement(name = "id_respuesta")
    protected long idRespuesta;
    @XmlElement(name = "texto_respuesta", required = true)
    protected String textoRespuesta;
    @XmlElement(name = "fecha_registrada", required = true)
    protected String fechaRegistrada;
    @XmlElement(name = "id_pregunta")
    protected long idPregunta;
    @XmlElement(name = "id_usuario")
    protected long idUsuario;

    /**
     * Obtiene el valor de la propiedad idRespuesta.
     * 
     */
    public long getIdRespuesta() {
        return idRespuesta;
    }

    /**
     * Define el valor de la propiedad idRespuesta.
     * 
     */
    public void setIdRespuesta(long value) {
        this.idRespuesta = value;
    }

    /**
     * Obtiene el valor de la propiedad textoRespuesta.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTextoRespuesta() {
        return textoRespuesta;
    }

    /**
     * Define el valor de la propiedad textoRespuesta.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTextoRespuesta(String value) {
        this.textoRespuesta = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaRegistrada.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaRegistrada() {
        return fechaRegistrada;
    }

    /**
     * Define el valor de la propiedad fechaRegistrada.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaRegistrada(String value) {
        this.fechaRegistrada = value;
    }

    /**
     * Obtiene el valor de la propiedad idPregunta.
     * 
     */
    public long getIdPregunta() {
        return idPregunta;
    }

    /**
     * Define el valor de la propiedad idPregunta.
     * 
     */
    public void setIdPregunta(long value) {
        this.idPregunta = value;
    }

    /**
     * Obtiene el valor de la propiedad idUsuario.
     * 
     */
    public long getIdUsuario() {
        return idUsuario;
    }

    /**
     * Define el valor de la propiedad idUsuario.
     * 
     */
    public void setIdUsuario(long value) {
        this.idUsuario = value;
    }

}
