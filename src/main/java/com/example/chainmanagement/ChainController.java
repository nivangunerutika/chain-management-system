
package com.example.chainmanagement;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ChainController {

    private final ChainRepository repository;

    public ChainController(ChainRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("chains", repository.findAll());
        return "dashboard";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("chain", new Chain());
        return "add-chain";
    }

    @PostMapping("/save")
    public String saveChain(@ModelAttribute Chain chain) {
        repository.save(chain);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteChain(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}
