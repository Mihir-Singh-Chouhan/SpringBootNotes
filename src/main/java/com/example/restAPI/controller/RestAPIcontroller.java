package com.example.restAPI.controller;

import com.example.restAPI.entity.generalEntry;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.restAPI.repository.GeneralEntryRepository;
import java.util.Optional;
import java.util.List;


@RestController
@RequestMapping("/general")  // for wraping the below endpoints
public class RestAPIcontroller {

  @Autowired
  private GeneralEntryRepository repo;

  @GetMapping  //http://localhost:8080/general
  public List<generalEntry> getAll(){
    return repo.findAll();
  }

  @PostMapping  //http://localhost:8080/general
    public generalEntry createEntry(@RequestBody generalEntry values){
         return repo.save(values);
    }

    @GetMapping("id/{myId}")  //http://localhost:8080/general/id/{id}
    public generalEntry getGeneralEntryById(@PathVariable Long myId){
       Optional<generalEntry> result = repo.findById(myId);
       return result.orElse(null);
    }

    @DeleteMapping("id/{myId}")  //http://localhost:8080/general/id/{id}
      public void deleteGeneralById(@PathVariable Long myId){

        repo.deleteById(myId);
    }

    @PutMapping("id/{Id}")  //http://localhost:8080/general/id/{id}
    public generalEntry updateGeneralById(@PathVariable Long Id, @RequestBody generalEntry payload ){
      payload.setId(Id);
      return repo.save(payload);
    }

}
