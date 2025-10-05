package tn.esprit.tpfoyer.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.entity.Foyer;
import tn.esprit.tpfoyer.service.interfaces.IFoyerService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/foyers")
@CrossOrigin(origins = "*")
public class FoyerController {

    private final IFoyerService foyerService;


    @GetMapping
    public List<Foyer> getAllFoyers() {
        return foyerService.retrieveAllFoyers();
    }


    @GetMapping("/{id}")
    public Foyer getFoyerById(@PathVariable("id") long idFoyer) {
        return foyerService.retrieveFoyer(idFoyer);
    }


    @PostMapping
    public Foyer addFoyer(@RequestBody Foyer f) {
        return foyerService.addFoyer(f);
    }


    @PutMapping("/{id}")
    public Foyer updateFoyer(@PathVariable("id") long idFoyer, @RequestBody Foyer f) {
        f.setIdFoyer(idFoyer);
        return foyerService.updateFoyer(f);
    }


    @DeleteMapping("/{id}")
    public void deleteFoyer(@PathVariable("id") long idFoyer) {
        foyerService.removeFoyer(idFoyer);
    }
}
