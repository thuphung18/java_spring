package com.example.CRUD_api_qlsv.DAO;

import com.example.CRUD_api_qlsv.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

@RepositoryRestResource(path = "students")
public interface StudentRepository extends JpaRepository <Student,Integer> {

}
