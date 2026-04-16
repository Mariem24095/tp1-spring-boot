package com.example.tp.Repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.tp.Student;
public interface StudentRepository extends JpaRepository<Student, Long> {
List<Student> findByName(String name);
}
