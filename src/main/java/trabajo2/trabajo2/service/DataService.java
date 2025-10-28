package trabajo2.trabajo2.service;

import trabajo2.trabajo2.model.Departamento;
import trabajo2.trabajo2.model.Empleado;
import trabajo2.trabajo2.model.Gerente;
import trabajo2.trabajo2.model.Nivel;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class DataService {

    // PUNTO 1
    public Stack<Empleado> crearEmpleadosVentasJuniorStack() {
        Stack<Empleado> empleados = new Stack<>();

        Empleado e1 = new Empleado("Ana", Nivel.JUNIOR, Departamento.VENTAS);
        e1.agregarVenta(100);
        e1.agregarVenta(120);
        e1.agregarVenta(90);
        e1.agregarVenta(110);
        e1.agregarVenta(95);

        Empleado e2 = new Empleado("Beatriz", Nivel.JUNIOR, Departamento.VENTAS);
        e2.agregarVenta(80);
        e2.agregarVenta(95);
        e2.agregarVenta(100);
        e2.agregarVenta(105);
        e2.agregarVenta(85);

        Empleado e3 = new Empleado("Carlos", Nivel.JUNIOR, Departamento.VENTAS);
        e3.agregarVenta(150);
        e3.agregarVenta(130);
        e3.agregarVenta(140);
        e3.agregarVenta(120);
        e3.agregarVenta(160);

        Empleado e4 = new Empleado("Diana", Nivel.JUNIOR, Departamento.VENTAS);
        e4.agregarVenta(90);
        e4.agregarVenta(95);
        e4.agregarVenta(100);
        e4.agregarVenta(85);
        e4.agregarVenta(110);

        Empleado e5 = new Empleado("Esteban", Nivel.JUNIOR, Departamento.VENTAS);
        e5.agregarVenta(110);
        e5.agregarVenta(115);
        e5.agregarVenta(120);
        e5.agregarVenta(100);
        e5.agregarVenta(105);

        Empleado e6 = new Empleado("Fernando", Nivel.MID, Departamento.TECNOLOGIA);
        e6.agregarVenta(50);
        e6.agregarVenta(60);
        e6.agregarVenta(55);
        e6.agregarVenta(65);
        e6.agregarVenta(70);

        empleados.push(e1);
        empleados.push(e2);
        empleados.push(e3);
        empleados.push(e4);
        empleados.push(e5);
        empleados.push(e6);

        return empleados;
    }

    public Gerente crearGerenteConEmpleados(Stack<Empleado> empleadosStack) {
        Gerente g = new Gerente("Jonathan", Nivel.JUNIOR, Departamento.VENTAS, 3);

        Deque<Empleado> dequeEmpleados = empleadosStack.stream()
                .filter(e -> e.getDepartamento() == Departamento.VENTAS)
                .collect(Collectors.toCollection(ArrayDeque::new));

        g.setEmpleados(dequeEmpleados);
        return g;
    }

    // PUNTO 2 Stack
    public List<String> listarConListIterator(Stack<Empleado> empleadosStack) {
        List<String> salida = new ArrayList<>();
        ListIterator<Empleado> it = empleadosStack.listIterator();
        while (it.hasNext()) {
            Empleado e = it.next();
            salida.add(String.format("%s - %s - %s", e.getNombre(), e.getNivel(), e.getDepartamento()));
        }
        return salida;
    }

    // PUNTO 2 Deque
    public List<String> listarConIterator(Deque<Empleado> empleadosDeque) {
        List<String> salida = new ArrayList<>();
        Iterator<Empleado> it = empleadosDeque.iterator();
        while (it.hasNext()) {
            Empleado e = it.next();
            salida.add(String.format("%s - %s - %s", e.getNombre(), e.getNivel(), e.getDepartamento()));
        }
        return salida;
    }

    // PUNTO 3
    public List<String> nombresEmpleadosDeTecnologia(Deque<Empleado> dequeEmpleados) {
        return dequeEmpleados.stream()
                .filter(e -> e.getDepartamento() == Departamento.TECNOLOGIA)
                .map(Empleado::getNombre)
                .collect(Collectors.toList());
    }

    // PUNTO 4
    public Function<Empleado, Integer> funcionSumaVentas() {
        return empleado -> empleado.getVentas().stream().mapToInt(Integer::intValue).sum();
    }

    // PUNTO 5
    public Optional<Empleado> obtenerPrimerEmpleado(Stack<Empleado> empleadosStack) {
        if (empleadosStack == null || empleadosStack.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(empleadosStack.peek());
    }
}