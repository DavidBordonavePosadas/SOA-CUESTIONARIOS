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
 * <p>Clase Java para QuestionType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="QuestionType"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="id_pregunta" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *         &lt;element name="text_pregunta" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="id_encuesta" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "QuestionType", propOrder = {
    "idPregunta",
    "textPregunta",
    "idEncuesta"
})
public class QuestionType {

    @XmlElement(name = "id_pregunta")
    protected long idPregunta;
    @XmlElement(name = "text_pregunta", required = true)
    protected String textPregunta;
    @XmlElement(name = "id_encuesta")
    protected long idEncuesta;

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
     * Obtiene el valor de la propiedad textPregunta.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTextPregunta() {
        return textPregunta;
    }

    /**
     * Define el valor de la propiedad textPregunta.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTextPregunta(String value) {
        this.textPregunta = value;
    }

    /**
     * Obtiene el valor de la propiedad idEncuesta.
     * 
     */
    public long getIdEncuesta() {
        return idEncuesta;
    }

    /**
     * Define el valor de la propiedad idEncuesta.
     * 
     */
    public void setIdEncuesta(long value) {
        this.idEncuesta = value;
    }

}
