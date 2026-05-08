/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.itson.sistemacajeroautomatico.modelo;

/**
 *
 * @author dag13
 */
public class UsuarioModel {
    // Atributos
    private int id;
    private String nombre;
    private String apellido;
    private String direccion;
    private String correo;
    private CuentaModel cuenta;
    
    // Constructores
    public UsuarioModel(){}

    public UsuarioModel(int id, String nombre, String apellido, String direccion, String correo, CuentaModel cuenta) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.direccion = direccion;
        this.correo = correo;
        this.cuenta = cuenta;
    }
    
    public UsuarioModel(String nombre, String apellido){
        this.nombre = nombre;
        this.apellido = apellido;
    }
    
    // Getters & Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    public CuentaModel getCuenta() {
        return cuenta;
    }
    public void setCuenta(CuentaModel cuenta) {
        this.cuenta = cuenta;
    }
}