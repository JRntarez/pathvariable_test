package com.mycompany.ejercicioRestaurante.restaurantController;

import com.mycompany.ejercicioRestaurante.Plato;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

@RestController
public class Controller {

    /*
    @GetMapping("/restaurante/{n}")
    public String traerPlato(@PathVariable int n){
        
        List<Plato> listaPlato = new ArrayList<Plato>();
        listaPlato.add(new Plato(1, "Pollo a la brasa", 12, "Pollo con papas y crema"));
        listaPlato.add(new Plato(2, "Ceviche", 14, "Ceviche de caballa"));
        listaPlato.add(new Plato(3, "Chicharron", 20, "Chicharron con mote"));
            
            for(Plato platito:listaPlato){
                if(platito.getN() == n){
                    return "El plato es: " + platito.getNombre() + ", su precio es de: " + platito.getPrecio() + " y contiene: " + platito.getDescripcion();
            }
        }
            return "No se encontro el plato";
    }*/
    
    /*
    @GetMapping("/restaurante/{n}")
    public Plato traerPlato(@PathVariable int n){
        List<Plato> listaPlatos = new ArrayList<Plato>();
        listaPlatos.add(new Plato(1, "Pollo a la brasa", 12, "Pollo con papas y crema"));
        listaPlatos.add(new Plato(2, "Ceviche", 14, "Ceviche de caballa"));
        listaPlatos.add(new Plato(3, "Chicharron", 20, "Chicharron con mote"));
        
        for(Plato platito:listaPlatos){
            if(platito.getN() == n){
                return platito;
            }
        }
        return null;
    }*/
    @GetMapping("/resta")
    public Plato traerPlato(@RequestParam int n){
        
        List<Plato> listaPlato = new ArrayList<Plato>();
        listaPlato.add(new Plato(1, "Pollo a la brasa", 12, "Pollo con papas y crema"));
        listaPlato.add(new Plato(2, "Ceviche", 14, "Ceviche de caballa"));
        listaPlato.add(new Plato(3, "Chicharron", 20, "Chicharron con mote"));
        
        for(Plato platito:listaPlato){
            if(platito.getN() == n){
                return platito;
            }
        }
        return null;
    }
}
