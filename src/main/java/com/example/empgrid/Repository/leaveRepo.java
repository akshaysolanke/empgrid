package com.example.empgrid.Repository;

import com.example.empgrid.Model.Leaves;
import org.springframework.data.jpa.repository.JpaRepository;

public interface leaveRepo extends JpaRepository<Leaves, String> {

   public Leaves findByStartdt(String startdt);
}
