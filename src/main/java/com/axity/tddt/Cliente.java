package com.axity.tddt;

public class Cliente {

private String nombre;
private String apellidoP;
private String direccion;
private String fechaNacimiento;
private String telefono;
private String password;

public Cliente(){

}
public Cliente(String nombre,String apellidoP,String direccion,String fechaNacimiento,
    String telefono,String password){
    this.nombre = nombre;
    this.apellidoP = apellidoP;
    this.direccion = direccion;
    this.fechaNacimiento = fechaNacimiento;
    this.telefono = telefono;
    this.password = password;
}
public String getNombre() {
    return nombre;
}
public void setNombre(String nombre) {
    this.nombre = nombre;
}
public String getApellidoP() {
    return apellidoP;
}
public void setApellidoP(String apellidoP) {
    this.apellidoP = apellidoP;
}
public String getDireccion() {
    return direccion;
}
public void setDireccion(String direccion) {
    this.direccion = direccion;
}
public String getFechaNacimiento() {
    return fechaNacimiento;
}
public void setFechaNacimiento(String fechaNacimiento) {
    this.fechaNacimiento = fechaNacimiento;
}
public String getTelefono() {
    return telefono;
}
public void setTelefono(String telefono) {
    this.telefono = telefono;
}
public String getPassword() {
    return password;
}
public void setPassword(String password) {
    this.password = password;
}

@Override
public String toString(){

    return "Cliente[nombre=" + nombre + "]";
}










}
