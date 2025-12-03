package com.example.endtermm;

import com.example.endtermm.dto.StudentDto;
import com.example.endtermm.service.StudentService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
public class StudentServiceTest {

    @Autowired
    private StudentService studentService;

    @Test
    void getAllTest() {
        List<StudentDto> studentDtos = studentService.getAll();
        Assertions.assertNotNull(studentDtos);
        Assertions.assertNotEquals(0, studentDtos.size());

        for (StudentDto studentDto : studentDtos) {
            Assertions.assertNotNull(studentDto);
            Assertions.assertNotNull(studentDto.getId());
            Assertions.assertNotNull(studentDto.getFirstName());
            Assertions.assertNotNull(studentDto.getLastName());
            Assertions.assertNotNull(studentDto.getTeacherId());
        }
    }

    @Test
    void getByIdTest() {
        List<StudentDto> allStudents = studentService.getAll();
        if (allStudents.isEmpty()) return;

        Random random = new Random();
        int randomIndex = random.nextInt(allStudents.size());
        Long someId = allStudents.get(randomIndex).getId();

        StudentDto studentDto = studentService.getById(someId);
        Assertions.assertNotNull(studentDto);
        Assertions.assertEquals(someId, studentDto.getId());
        Assertions.assertNotNull(studentDto.getFirstName());
        Assertions.assertNotNull(studentDto.getLastName());
        Assertions.assertNotNull(studentDto.getTeacherId());

        StudentDto nonExistent = studentService.getById(-1L);
        Assertions.assertNull(nonExistent);
    }

    @Test
    void addStudentTest() {
        StudentDto studentDto = new StudentDto();
        studentDto.setFirstName("Tomiris");
        studentDto.setLastName("Amangeldieva");
        studentDto.setTeacherId(1L);

        StudentDto createdStudent = studentService.addStudent(studentDto);

        Assertions.assertNotNull(createdStudent);
        Assertions.assertNotNull(createdStudent.getId());
        Assertions.assertEquals(studentDto.getFirstName(), createdStudent.getFirstName());
        Assertions.assertEquals(studentDto.getLastName(), createdStudent.getLastName());
        Assertions.assertEquals(studentDto.getTeacherId(), createdStudent.getTeacherId());

        StudentDto getStudent = studentService.getById(createdStudent.getId());
        Assertions.assertNotNull(getStudent);
        Assertions.assertEquals(createdStudent.getId(), getStudent.getId());
        Assertions.assertEquals(createdStudent.getFirstName(), getStudent.getFirstName());
        Assertions.assertEquals(createdStudent.getLastName(), getStudent.getLastName());
        Assertions.assertEquals(createdStudent.getTeacherId(), getStudent.getTeacherId());
    }

    @Test
    void updateStudentTest() {
        List<StudentDto> allStudents = studentService.getAll();
        if (allStudents.isEmpty()) return;

        Random random = new Random();
        int randomIndex = random.nextInt(allStudents.size());
        Long someId = allStudents.get(randomIndex).getId();

        StudentDto studentDto = new StudentDto();
        studentDto.setFirstName("update");
        studentDto.setLastName("update");
        studentDto.setTeacherId(1L);

        StudentDto updatedStudent = studentService.updateStudent(someId, studentDto);
        Assertions.assertNotNull(updatedStudent);
        Assertions.assertEquals(someId, updatedStudent.getId());
        Assertions.assertEquals(studentDto.getFirstName(), updatedStudent.getFirstName());
        Assertions.assertEquals(studentDto.getLastName(), updatedStudent.getLastName());
        Assertions.assertEquals(studentDto.getTeacherId(), updatedStudent.getTeacherId());

        StudentDto checkStudent = studentService.getById(someId);
        Assertions.assertNotNull(checkStudent);
        Assertions.assertEquals(updatedStudent.getId(), checkStudent.getId());
        Assertions.assertEquals(updatedStudent.getFirstName(), checkStudent.getFirstName());
        Assertions.assertEquals(updatedStudent.getLastName(), checkStudent.getLastName());
        Assertions.assertEquals(updatedStudent.getTeacherId(), checkStudent.getTeacherId());
    }

    @Test
    void deleteStudentTest() {
        List<StudentDto> allStudents = studentService.getAll();
        if (allStudents.isEmpty()) return;

        Random random = new Random();
        int randomIndex = random.nextInt(allStudents.size());
        Long someId = allStudents.get(randomIndex).getId();

        Assertions.assertTrue(studentService.deleteStudent(someId));

        StudentDto studentDto = studentService.getById(someId);
        Assertions.assertNull(studentDto);
    }
}
