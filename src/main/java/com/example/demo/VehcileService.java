package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehcileService {
    @Autowired
    private VehcileRepo vehcileRepo;

    public Vehcile enterVehcile(Vehcile vehcile) {
       System.out.println("saving vahcile with name : - >   "+vehcile.getName());
      return vehcileRepo.save(vehcile);
    }


    public List<Vehcile> getAllInfo() {
        return vehcileRepo.findAll();
    }
}
