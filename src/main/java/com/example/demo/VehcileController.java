package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class VehcileController {

    @Autowired
    public final VehcileService vehcileService;

    public VehcileController(VehcileService vehcileService) {
        this.vehcileService = vehcileService;
    }

    @PostMapping("/enter")
    public Vehcile saveVehcile(@RequestBody Vehcile vehcile){
        System.out.println("making call for saving vahcile with name : - >   "+vehcile.getName());
         return vehcileService.enterVehcile(vehcile);
    }

    @GetMapping("/getMyVehcile")
    public String getVehcile(){
        return "vechile name is Range Rover";
    }
    @GetMapping("/getAll")
    public List<Vehcile> getAllVehcile(){
        return  vehcileService.getAllInfo();
    }

}
