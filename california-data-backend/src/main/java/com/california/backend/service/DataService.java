package com.california.backend.service;

import org.springframework.stereotype.Service;
import com.california.backend.repository.WildfireRepository;
import java.util.List;
import com.california.backend.model.WildfireData;


@Service
public class DataService {
    private final WildfireRepository wildfireRepository;
    public DataService(WildfireRepository wildfireRepository){
        this.wildfireRepository = wildfireRepository;
    }
    public List<WildfireData> getWildfireData(){
        return wildfireRepository.findAll();
    }

    
}
