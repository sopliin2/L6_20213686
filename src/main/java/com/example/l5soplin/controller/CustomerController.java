package com.example.l5soplin.controller;

import com.example.l5soplin.entity.Customer;
import com.example.l5soplin.repository.CustomerRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Optional;

@Controller
@RequestMapping("/clientes")
public class CustomerController {
    final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping(value = {"", "/", "list"})
    public String listarClientes(Model model) {
        model.addAttribute("listaClientes", customerRepository.findAll());
        return "customer/list";
    }

    @GetMapping("/new")
    public String nuevoClienteFrm() {
        return "customer/newFrm";
    }

    @PostMapping("/save")
    public String guardarCustomer(@ModelAttribute("customer") Customer customer) {
        customerRepository.save(customer);
        return "redirect:/customer";
    }

    @GetMapping("/edit")
    public String editarCustomer(Model model, @ModelAttribute("customer") Customer customer, @RequestParam("id") int id) {
        Optional<Customer> optCustomer = customerRepository.findById(id);

        if (optCustomer.isPresent()) {
            customer = optCustomer.get();
            model.addAttribute("customer", customer);
            return "customer/editFrm";
        } else {
            return "redirect:/customer";
        }
    }

    @GetMapping("/delete")
    public String borrarCustomer(@RequestParam("id") int id, RedirectAttributes attr) {
        Optional<Customer> optional = customerRepository.findById(id);

        if (optional.isPresent()) {
            customerRepository.deleteById(id);
        }
        attr.addFlashAttribute("msg", "cliente borrado exitosamente");
        return "redirect:/customer";
    }
}
