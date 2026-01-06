package com.california.backend.controller;
import org.springframework.web.bind.annotation.RestController;
import com.california.backend.service.DataService;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;
import com.california.backend.model.WildfireData;


@RestController

public class DataController {
    private final DataService dataService;
    public DataController(DataService dataService){
        this.dataService = dataService;
    }

    @GetMapping("/api/wildfires")
    public List<WildfireData> getAllWildfires(){
        return dataService.getWildfireData();
    }
    
}
