package com.mototodo.mototodo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.mototodo.mototodo.entity.Bancos;
import com.mototodo.mototodo.entity.Motos;
import com.mototodo.mototodo.servicio.BancoService;
import com.mototodo.mototodo.servicio.MotoServicio;

/**
 * Controlador encargado de manejar todas las funcionalidades relacionadas
 * con la simulación de financiamiento de motos dentro del sistema MotoTodo.
 * 
 * Este controlador permite:
 * <ul>
 *   <li>Mostrar el formulario donde el usuario elige la moto, el banco y los meses.</li>
 *   <li>Calcular la cuota mensual, intereses y total a pagar según la tasa de cada banco.</li>
 * </ul>
 * 
 * Utiliza servicios de motos y bancos para obtener la información necesaria.
 */
@Controller
@RequestMapping("/financiar")
public class ControladorBanco {

    @Autowired
    private BancoService bancoService;

    @Autowired
    private MotoServicio motoServicio;

    /**
     * Muestra el formulario en el cual el usuario puede seleccionar
     * una moto, un banco y las condiciones de financiamiento.
     * 
     * @param model Modelo usado para enviar listas de motos y bancos a la vista.
     * @return El nombre de la vista "financiar".
     */
    @GetMapping
    public String mostrarFormularioFinanciar(Model model) {
        model.addAttribute("motos", motoServicio.listarMotos());
        model.addAttribute("bancos", bancoService.listar());
        return "financiar";
    }

    /**
     * Procesa los datos enviados desde el formulario y calcula:
     * <ul>
     *   <li>La cuota mensual</li>
     *   <li>El total pagado</li>
     *   <li>Los intereses generados</li>
     * </ul>
     *
     * Usa la fórmula de anualidad para calcular la cuota:
     * <pre>
     * cuota = P * (i * (1 + i)^n) / ((1 + i)^n - 1)
     * </pre>
     *
     * @param motoId ID de la moto seleccionada.
     * @param bancoId ID del banco seleccionado.
     * @param meses Número de meses del crédito.
     * @param cuotaInicialIngresada Valor opcional de la cuota inicial (puede ser null).
     * @param model Modelo para enviar los resultados a la vista.
     * @return La vista "resultado-financiar" con todos los cálculos realizados.
     */
    @PostMapping("/calcular")
    public String calcularFinanciamiento(
            @RequestParam Long motoId,
            @RequestParam Long bancoId,
            @RequestParam int meses,
            @RequestParam(name = "cuotaini", required = false) Double cuotaInicialIngresada,
            Model model) {

        Motos motos = motoServicio.obtenerMotosid(motoId);
        Bancos bancos = bancoService.obtenerPorId(bancoId);

        double precioMoto = motos.getPrecio();

        // Cuota inicial opcional (si es null, se usa 0)
        double cuotaInicial = (cuotaInicialIngresada != null) ? cuotaInicialIngresada : 0;

        // Capital financiado
        double P = precioMoto - cuotaInicial;

        // Conversión de tasa porcentual a decimal
        double i = bancos.getTasa() / 100;

        int n = meses;

        // Fórmula de cuota fija mensual
        double cuota = P * (i * Math.pow(1 + i, n)) / (Math.pow(1 + i, n) - 1);

        // Total a pagar durante todo el crédito
        double totalpagado = cuota * n;

        // Intereses generados
        double intereses = totalpagado - P;

        // Enviar datos a la vista
        model.addAttribute("motos", motos);
        model.addAttribute("banco", bancos);
        model.addAttribute("meses", meses);
        model.addAttribute("cuota", cuota);
        model.addAttribute("totalpagado", totalpagado);
        model.addAttribute("intereses", intereses);
        model.addAttribute("cuotaInicialIngresada", cuotaInicialIngresada);

        return "resultado-financiar";
    }
}
