package com.example.ep_saidbacotichrenjel_unidad4_20_11_2025;

public class Empresa {

    private int IdEmpresa;
    private String Nombre;
    private String Telefono;
    private String Domicillio;
    private String Observaciones;
    private String Contacto;
    private String Abreviatura;

    public Empresa() {
    }

    public Empresa(int IdEmpresa, String Nombre, String Telefono, String Domicillio, String Observaciones, String Contacto, String Abreviatura) {
        this.IdEmpresa = IdEmpresa;
        this.Nombre = Nombre;
        this.Telefono = Telefono;
        this.Domicillio = Domicillio;
        this.Observaciones = Observaciones;
        this.Contacto = Contacto;
        this.Abreviatura = Abreviatura;
    }

    public int getIdEmpresa() {
        return IdEmpresa;
    }

    public void setIdEmpresa(int IdEmpresa) {
        this.IdEmpresa = IdEmpresa;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }
    public String getTelefono() {
        return Telefono;
    }

    public void setTelefono(String Telefono) {
        this.Telefono = Telefono;
    }
    public String getDomicillio() {
        return Domicillio;
    }

    public void setDomicillio(String Domicillio) {
        this.Domicillio = Domicillio;
    }
    public String getObservaciones() {
        return Observaciones;
    }

    public void setObservaciones(String Observaciones) {
        this.Observaciones = Observaciones;
    }
    public String getContacto() {
        return Contacto;
    }

    public void setContacto(String Contacto) {
        this.Contacto = Contacto;
    }
    public String getAbreviatura() {
        return Abreviatura;
    }

    public void setAbreviatura(String Abreviatura) {
    this.Abreviatura = Abreviatura;
    }



}
