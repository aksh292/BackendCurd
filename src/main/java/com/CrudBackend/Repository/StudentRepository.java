package com.CrudBackend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.CrudBackend.Entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {}