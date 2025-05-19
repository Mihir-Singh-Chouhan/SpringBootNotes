package com.example.restAPI.controller;

import com.example.restAPI.entity.generalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/general")  // for wraping the below endpoints
public class RestAPIcontroller {

    private Map<Long,generalEntry> generalEntries = new HashMap();

  @GetMapping  //http://localhost:8080/general
  public List<generalEntry> getAll(){
    return new ArrayList<>(generalEntries.values());
  }

  @PostMapping  //http://localhost:8080/general
    public boolean createEntry(@RequestBody generalEntry values){
      generalEntries.put(values.getId(), values);
          return true;
    }

    @GetMapping("id/{myId}")  //http://localhost:8080/general/id/{id}
    public generalEntry getGeneralEntryById(@PathVariable Long myId){
       return generalEntries.get(myId);
    }

    @DeleteMapping("id/{myId}")  //http://localhost:8080/general/id/{id}
      public generalEntry deleteGeneralById(@PathVariable Long myId){

        return generalEntries.remove(myId);
    }

    @PutMapping("id/{Id}")  //http://localhost:8080/general/id/{id}
    public generalEntry updateGeneralById(@PathVariable Long Id, @RequestBody generalEntry payload ){
      return generalEntries.put(Id,payload);
    }

}
