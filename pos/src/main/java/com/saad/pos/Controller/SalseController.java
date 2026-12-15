package com.saad.pos.Controller;


import com.saad.pos.Entity.SalseEntity;
import com.saad.pos.Service.SalseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping(path = "/salse")
@RestController
public class SalseController {

    @Autowired
    private SalseService salseService;


    @GetMapping(path = "/getallsales")
    public List<SalseEntity> getallSalse(){
        return salseService.getallSalse();
    }


}
