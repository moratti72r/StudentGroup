package org.studentgroup.repository;

import org.springframework.data.repository.query.Param;
import org.studentgroup.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByGroupIdOrderByFullNameAsc(@Param("groupId") Long groupId);

    Long countByGroup_Id(Long id);
}
