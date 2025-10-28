package trabajo2.trabajo2.controller;

import trabajo2.trabajo2.model.Empleado;
import trabajo2.trabajo2.model.Gerente;
import trabajo2.trabajo2.service.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


import java.util.Deque;
import java.util.List;
import java.util.Optional;
import java.util.Stack;
import java.util.function.Function;

@Controller
public class HomeController {

    @Autowired
    private DataService dataService;

    @GetMapping("/")
    public String index(Model model) {

        // PUNTO 1: crear empleados y gerente
        Stack<Empleado> empleadosStack = dataService.crearEmpleadosVentasJuniorStack();
        Gerente gerente = dataService.crearGerenteConEmpleados(empleadosStack);

        // PUNTO 2: ListIterator del Stack y Iterator del Deque
        List<String> listadoConListIterator = dataService.listarConListIterator(empleadosStack);
        List<String> listadoConIterator = dataService.listarConIterator(gerente.getEmpleados());

        // PUNTO 3: convertir Stack a Deque y mostrar nombres de TECNOLOGIA (en este ejemplo no hay; demostración)
        Deque<Empleado> dequeEmpleados = new java.util.ArrayDeque<>(empleadosStack);
        List<String> nombresTecnologia = dataService.nombresEmpleadosDeTecnologia(dequeEmpleados);

        // PUNTO 4: Function que suma las ventas
        Function<Empleado, Integer> sumaVentas = dataService.funcionSumaVentas();

        // PUNTO 5: llamar verTotalVentas en un empleado
        Optional<Empleado> primerEmpleadoOpt = dataService.obtenerPrimerEmpleado(empleadosStack);
        Integer totalVentasPrimerEmpleado = null;
        if (primerEmpleadoOpt.isPresent()) {
            Empleado primerEmpleado = primerEmpleadoOpt.get();
            totalVentasPrimerEmpleado = primerEmpleado.verTotalVentas(sumaVentas); // imprime en consola y retorna total
        }

        // Pasar todo al modelo para Thymeleaf
        model.addAttribute("listadoConListIterator", listadoConListIterator);
        model.addAttribute("listadoConIterator", listadoConIterator);
        model.addAttribute("nombresTecnologia", nombresTecnologia);
        model.addAttribute("totalVentasPrimerEmpleado", totalVentasPrimerEmpleado);
        model.addAttribute("primerEmpleadoNombre", primerEmpleadoOpt.map(Empleado::getNombre).orElse("N/A"));
        model.addAttribute("gerente", gerente);

        return "index";
    }
}
