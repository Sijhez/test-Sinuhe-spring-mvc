package com.sinuhe.test.springboot.controllers;

import com.sinuhe.test.springboot.entities.User;
import com.sinuhe.test.springboot.services.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.beans.PropertyEditorSupport;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Optional;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    private static final DateTimeFormatter HTML_DATE_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE; // yyyy-MM-dd, formato que exige <input type="date">
    private static final DateTimeFormatter DB_DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(String.class, "birthDate", new PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                if (text == null || text.isBlank()) {
                    setValue(text);
                    return;
                }
                setValue(LocalDate.parse(text, HTML_DATE_FORMAT).format(DB_DATE_FORMAT));
            }

            @Override
            public String getAsText() {
                String value = (String) getValue();
                if (value == null || value.isBlank()) {
                    return value;
                }
                return LocalDate.parse(value, DB_DATE_FORMAT).format(HTML_DATE_FORMAT);
            }
        });
    }

    @GetMapping("/")
    public String view(Model model) {
        return "index";
    }

    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("title", "Crear Usuario");
        return "form";
    }

    @PostMapping
    public String form(@Valid User user, BindingResult bindingResult,
                        @RequestParam(required = false) String hobby1,
                        @RequestParam(required = false) String hobby2,
                        @RequestParam(required = false) String hobby3,
                        @RequestParam(required = false) String hobby4,
                        Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("title", "Crear Usuario");
            return "form";
        }

        String message = "El usuario" + user.getName() + " se ha creado con exito!";

        String hobbies = Arrays.asList(hobby1, hobby2, hobby3, hobby4).stream()
                .filter(h -> h != null && !h.isBlank())
                .collect(Collectors.joining(", "));
        user.setHobbies(hobbies);

        service.save(user);//dependiendo si trae el ID se hace Update o Create
        redirectAttributes.addFlashAttribute("success", message);
        redirectAttributes.addFlashAttribute("createdUser", user);
        return "redirect:/users/";
    }


}
