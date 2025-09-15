package com.bornas.crudapi.rest.Controller;

import com.bornas.crudapi.rest.Model.User;
import com.bornas.crudapi.rest.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
public class ApiController {

    @Autowired
    private UserRepo userRepo;

    //Welcome Page
    @GetMapping(value = "/")
    public String getPage() {
        return "Welcome";
    }

    //Create user
    @GetMapping(value = "/user")
    public List<User> getUsers(){
        return userRepo.findAll();
    }

    //Save user
    @PostMapping(value = "/save")
    public String saveUser(@RequestBody User user) {
         userRepo.save(user);
         return "saved";
    }

    //Update
    @PutMapping(value = "update/{id}")
    public String updateUser (@PathVariable long id, @RequestBody User user){
        User updatedUser = userRepo.findById(id).get();
        updatedUser.setFirstname(user.getFirstname());
        updatedUser.setLastname(user.getLastname());
        updatedUser.setOccupation(user.getOccupation());
        updatedUser.setAge(user.getAge());
        userRepo.save(updatedUser);
        return "Updated";
    }

    @DeleteMapping(value = "/delete/{id}")
    public String deleteUser(@PathVariable long id) {
        User deleteUser = userRepo.findById(id).get();
        userRepo.delete(deleteUser);
        return "Delete user with the id: "+id;

    }

}
