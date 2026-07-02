package shuuriye.studentmsca231.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import shuuriye.studentmsca231.Model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}