package com.example.empgrid.Repository;

import com.example.empgrid.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface userRepo extends JpaRepository<User, String> {
}
