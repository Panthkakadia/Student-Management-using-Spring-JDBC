package com.example.StudentManagementUsingSpringJDBC.dao;


import com.example.StudentManagementUsingSpringJDBC.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class StudentDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // INSERT
    public void save(Student s) {
        jdbcTemplate.update(
                "INSERT INTO student (name, email, course) VALUES (?, ?, ?)",
                s.getName(), s.getEmail(), s.getCourse()
        );
    }

    // SELECT ALL
    public List<Student> findAll() {
        return jdbcTemplate.query(
                "SELECT * FROM student",
                BeanPropertyRowMapper.newInstance(Student.class)
        );
    }

    // SELECT BY ID
    public Student findById(int id) {
        return jdbcTemplate.queryForObject(
                "SELECT * FROM student WHERE id = ?",
                BeanPropertyRowMapper.newInstance(Student.class), id
        );
    }

    // UPDATE
    public void update(Student s) {
        jdbcTemplate.update(
                "UPDATE student SET name=?, email=?, course=? WHERE id=?",
                s.getName(), s.getEmail(), s.getCourse(), s.getId()
        );
    }

    // DELETE
    public void delete(int id) {
        jdbcTemplate.update("DELETE FROM student WHERE id=?", id);
    }
}
