package com.example.empgrid.DAO;

import com.example.empgrid.Model.Leaves;
import com.example.empgrid.Model.User;
import com.example.empgrid.Repository.leaveRepo;
import com.example.empgrid.Repository.userRepo;
import com.example.empgrid.Service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class userDao implements userService {

    @Autowired
    userRepo ur;

    @Autowired
    leaveRepo lr;

    @Override
    public User saveuserdata(User u1) {
        return ur.save(u1);
    }

    @Override
    public Leaves applyleave(Leaves l1) {
       return lr.save(l1);
    }

    @Override
    public void confirmleave(String date) {

        Leaves l1=lr.findByStartdt(date);
        l1.setStatus("confirmed");
        lr.save(l1);
    }

    @Override
    public void rejectleave(String date) {

       Leaves l1= lr.findByStartdt(date);
       l1.setStatus("Rejected");
       lr.save(l1);
    }
}
