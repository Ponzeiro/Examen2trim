package edu.abr.demo.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "vida_laboral")
public class Vida_Laboral {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 5)
    private Long persona_id;
    @Column(length = 5)
    private Long trabajo_id;
    @Column(length = 5)
    private int anho_fiscal;
    @Column(length = 50)
    private String tipo_contrato;
    @Column(length = 7)
    private double salario_bruto_anual;

    @ManyToMany(mappedBy = "vida_laboral")
    @JsonIgnore

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public Long getPersona_id() {
        return persona_id;
    }
    public void setPersona_id(Long persona_id) {
        this.persona_id = persona_id;
    }
    public Long getTrabajo_id() {
        return trabajo_id;
    }
    public void setTrabajo_id(Long trabajo_id) {
        this.trabajo_id = trabajo_id;
    }
    public int getAnho_fiscal() {
        return anho_fiscal;
    }
    public void setAnho_fiscal(int anho_fiscal) {
        this.anho_fiscal = anho_fiscal;
    }
    public String getTipo_contrato() {
        return tipo_contrato;
    }
    public void setTipo_contrato(String tipo_contrato) {
        this.tipo_contrato = tipo_contrato;
    }
    public double getSalario_bruto_anual() {
        return salario_bruto_anual;
    }
    public void setSalario_bruto_anual(double salario_bruto_anual) {
        this.salario_bruto_anual = salario_bruto_anual;
    }
    public Vida_Laboral() {
    }
    public Vida_Laboral(Long id, Long persona_id, Long trabajo_id, int anho_fiscal, String tipo_contrato,
            double salario_bruto_anual) {
        this.id = id;
        this.persona_id = persona_id;
        this.trabajo_id = trabajo_id;
        this.anho_fiscal = anho_fiscal;
        this.tipo_contrato = tipo_contrato;
        this.salario_bruto_anual = salario_bruto_anual;
    }
    @Override
    public String toString() {
        return "Vida_Laboral [id=" + id + ", persona_id=" + persona_id + ", trabajo_id=" + trabajo_id + ", anho_fiscal="
                + anho_fiscal + ", tipo_contrato=" + tipo_contrato + ", salario_bruto_anual=" + salario_bruto_anual
                + "]";
    }

    

    

}
