package trabajo2.trabajo2.model;

import java.util.Stack;
import java.util.function.Function;

public class Empleado {
    private String nombre;
    private Nivel nivel;
    private Departamento departamento;
    private Stack<Integer> ventas = new Stack<>();

    // Constructor vacío
    public Empleado() {
    }

    // Constructor con nombre, nivel y departamento
    public Empleado(String nombre, Nivel nivel, Departamento departamento) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.departamento = departamento;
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

    public void setVentas(Stack<Integer> ventas) {
        this.ventas = ventas;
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

    public Stack<Integer> getVentas() {
        return ventas;
    }

    // agregar venta
    public void agregarVenta(int montoPeriodo) {
        this.ventas.push(montoPeriodo);
    }

    // verTotalVentas
    public int verTotalVentas(Function<Empleado, Integer> sumaVentasFuncion) {
        int total = sumaVentasFuncion.apply(this);
        System.out.println("Empleado " + this.nombre + " tiene total de ventas: " + total);
        return total;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "nombre='" + nombre + '\'' +
                ", nivel=" + nivel +
                ", departamento=" + departamento +
                ", ventas=" + ventas +
                '}';
    }
}