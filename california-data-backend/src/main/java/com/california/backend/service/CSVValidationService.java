package com.california.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;
import java.util.ArrayList;
import java.io.IOException;

@Service
public class CSVValidationService {
    public List<String> validateCSV(MultipartFile file) throws IOException{
        List<String> errors = new ArrayList<>();
        
        if (file == null || file.isEmpty()){
            errors.add("File was EMPTY or NULL, please try again.");
        }

        String filename = file.getOriginalFilename();
        if(filename != null && !filename.toLowerCase().endsWith(".csv")){
            errors.add("Sorry but we only accept .csv files. Please use .csv files.");
        }

        if (!"text/csv".equals(file.getContentType())){
            errors.add("Sorry but the file type we accept is neither .text or a .csv. Please use either .text or .csv");
        }
        
        return errors;
    }

    
}
