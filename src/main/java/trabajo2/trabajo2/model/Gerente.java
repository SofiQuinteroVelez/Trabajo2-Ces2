package trabajo2.trabajo2.model;

import java.util.ArrayDeque;
import java.util.Deque;

public class Gerente {
    private String nombre;
    private Nivel nivel;
    private Departamento departamento;
    private Deque<Empleado> empleados = new ArrayDeque<>();
    private int proyectosExitosos;


    public Gerente() {
    }

    public Gerente(String nombre, Nivel nivel, Departamento departamento, int proyectosExitosos) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.departamento = departamento;
        this.proyectosExitosos = proyectosExitosos;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    public void setEmpleados(Deque<Empleado> empleados) {
        this.empleados = empleados;
    }

    public void setProyectosExitosos(int proyectosExitosos) {
        this.proyectosExitosos = proyectosExitosos;
    }


    public String getNombre() {
        return nombre;
    }

    public Nivel getNivel() {
        return nivel;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public Deque<Empleado> getEmpleados() {
        return empleados;
    }

    public int getProyectosExitosos() {
        return proyectosExitosos;
    }

    @Override
    public String toString() {
        return "Gerente{" +
                "nombre='" + nombre + '\'' +
                ", nivel=" + nivel +
                ", departamento=" + departamento +
                ", empleados=" + empleados +
                ", proyectosExitosos=" + proyectosExitosos +
                '}';
    }
}
