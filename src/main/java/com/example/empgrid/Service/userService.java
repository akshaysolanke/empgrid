package com.example.empgrid.Service;

import com.example.empgrid.Model.Leaves;
import com.example.empgrid.Model.User;
import org.springframework.stereotype.Service;


public interface userService {

    public User saveuserdata(User u1);

    public Leaves applyleave(Leaves l1);

    public void confirmleave(String date);

    public void rejectleave(String date);
}
