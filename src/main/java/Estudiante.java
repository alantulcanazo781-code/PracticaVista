/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ESTEFANIA
 */
public class Estudiante {
    private String nombre;
    private String apellido;
    private String cedula;
    private String telefono;
    private boolean genero;

    public Estudiante() {
    }

    public Estudiante(String nombre, String apellido, String cedula, String telefono, boolean genero) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.telefono = telefono;
        this.genero = genero;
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

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public boolean isGenero() {
        return genero;
    }

    public void setGenero(boolean genero) {
        this.genero = genero;
    }
    
     public String validarGenero(){
        if(genero==true){
            return "Masculino";
        }else{
            return "Femenino";
        }
     }
   public void imprimirEstudiante(){
       System.out.println("--- Información del estudiante ---");
       System.out.println("nombre" + nombre);
       System.out.println("apellido" + apellido);
       System.out.println("cedula" + cedula);
       System.out.println("telefono" + telefono);
       System.out.println("genero" + validarGenero());
       
   }
  // En tu clase Estudiante.java

public String obtenerInfoEstudiante(){
    String info = """
                  --- Informaci\u00f3n del estudiante ---
                  Nombre: """ + nombre + "\n"
                + "Apellido: " + apellido + "\n"
                + "Cédula: " + cedula + "\n"
                + "Teléfono: " + telefono + "\n"
                + "Género: " + validarGenero() + "\n";
    
    // Opcional: Imprimir en consola de igual forma para debug
    System.out.println(info); 
    
    return info;
}
   
}
