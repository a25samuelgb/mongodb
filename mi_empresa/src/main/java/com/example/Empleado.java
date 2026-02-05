package com.example;

public class Empleado {

    private int id;
    private String nombre;
    private int depto;
    private int salario;
    private String fechaalta;
    private String oficio = "No asignado";
    private int comision = 0;


    public Empleado(String nombre, int departamento, int salario, String fechaalta) {
        this.nombre = nombre;
        this.depto = departamento;
        this.salario = salario;
        this.fechaalta = fechaalta;
    }

    public Empleado(String nombre, int departamento, int salario, String fechaalta, String oficio) {
        this.nombre = nombre;
        this.depto = departamento;
        this.salario = salario;
        this.fechaalta = fechaalta;
        this.oficio = oficio;
    }

    public Empleado(String nombre, int departamento, int salario, String fechaalta, String oficio, int comision) {
        this.nombre = nombre;
        this.depto = departamento;
        this.salario = salario;
        this.fechaalta = fechaalta;
        this.oficio = oficio;
        this.comision = comision;
    }


    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDepartamento() {
        return depto;
    }

    public int getSalario() {
        return salario;
    }

    public String getFechaAlta() {
        return fechaalta;
    }

    public String getOficio() {
        return oficio;
    }

    public int getComision() {
        return comision;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDepartamento(int departamento) {
        this.depto = departamento;
    }

    public void setSalario(int salario) {
        this.salario = salario;
    }

    public void setFechaAlta(String fechaalta) {
        this.fechaalta = fechaalta;
    }

    public void setOficio(String oficio) {
        this.oficio = oficio;
    }

    public void setComision(int comision) {
        this.comision = comision;
    }

}