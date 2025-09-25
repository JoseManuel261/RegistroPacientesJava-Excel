
package com.proyectofinal;


public class Pacientes {
    String nombre;
    String procedimiento;
    int dia;
    String mes;
    int año;
    
    public static void main(String[] args) {
        // TODO code application logic here
        RegistroPacientes jFrame = new RegistroPacientes();
        jFrame.setVisible(true);
    }

    public Pacientes() {
    }

    public Pacientes(String nombre, String procedimiento, int dia, String mes, int año) {
        this.nombre = nombre;
        this.procedimiento = procedimiento;
        this.dia = dia;
        this.mes = mes;
        this.año = año;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getProcedimiento() {
        return procedimiento;
    }

    public void setProcedimiento(String procedimiento) {
        this.procedimiento = procedimiento;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    @Override
    public String toString() {
        return "Pacientes{" + "nombre=" + nombre + ", procedimiento=" + procedimiento + ", dia=" + dia + ", mes=" + mes + ", a\u00f1o=" + año + '}';
    }

    
    
}
