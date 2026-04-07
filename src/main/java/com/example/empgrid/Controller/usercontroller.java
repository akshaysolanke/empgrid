package com.example.empgrid.Controller;

import com.example.empgrid.Model.Leaves;
import com.example.empgrid.Model.User;
import com.example.empgrid.Service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class usercontroller {

    @Autowired
    userService us;

    @PostMapping("/saveuser")
    public User saveuser(@RequestBody User u1)
    {
        return us.saveuserdata(u1);

    }

    @PostMapping("applyleave")
    public Leaves applyleave(@RequestBody Leaves l1)
    {
         return us.applyleave(l1);

    }
}
