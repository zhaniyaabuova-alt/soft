package com.example.endtermm;

import com.example.endtermm.dto.TeacherDto;
import com.example.endtermm.service.TeacherService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Random;

@SpringBootTest
public class TeacherServiceTest {

    @Autowired
    private TeacherService teacherService;

    @Test
    void getAllTest() {
        List<TeacherDto> teacherDtos = teacherService.getAll();
        Assertions.assertNotNull(teacherDtos);
        Assertions.assertNotEquals(0, teacherDtos.size());

        for (TeacherDto teacherDto : teacherDtos) {
            Assertions.assertNotNull(teacherDto);
            Assertions.assertNotNull(teacherDto.getId());
            Assertions.assertNotNull(teacherDto.getFirstName());
            Assertions.assertNotNull(teacherDto.getLastName());
            Assertions.assertNotNull(teacherDto.getEmail());
        }
    }

    @Test
    void getByIdTest() {
        List<TeacherDto> allTeachers = teacherService.getAll();
        if (allTeachers.isEmpty()) return;

        Random random = new Random();
        int randomIndex = random.nextInt(allTeachers.size());
        Long someId = allTeachers.get(randomIndex).getId();

        TeacherDto teacherDto = teacherService.getById(someId);
        Assertions.assertNotNull(teacherDto);
        Assertions.assertEquals(someId, teacherDto.getId());
        Assertions.assertNotNull(teacherDto.getFirstName());
        Assertions.assertNotNull(teacherDto.getLastName());
        Assertions.assertNotNull(teacherDto.getEmail());

        TeacherDto nonExistent = teacherService.getById(-1L);
        Assertions.assertNull(nonExistent);
    }

    @Test
    void addTeacherTest() {
        TeacherDto teacherDto = new TeacherDto();
        teacherDto.setFirstName("Gulim");
        teacherDto.setLastName("Zhambolatkuzy");
        teacherDto.setEmail("gulim@example.com");

        TeacherDto createdTeacher = teacherService.addTeacher(teacherDto);

        Assertions.assertNotNull(createdTeacher);
        Assertions.assertNotNull(createdTeacher.getId());
        Assertions.assertEquals(teacherDto.getFirstName(), createdTeacher.getFirstName());
        Assertions.assertEquals(teacherDto.getLastName(), createdTeacher.getLastName());
        Assertions.assertEquals(teacherDto.getEmail(), createdTeacher.getEmail());

        TeacherDto getTeacher = teacherService.getById(createdTeacher.getId());
        Assertions.assertNotNull(getTeacher);
        Assertions.assertEquals(createdTeacher.getId(), getTeacher.getId());
        Assertions.assertEquals(createdTeacher.getFirstName(), getTeacher.getFirstName());
        Assertions.assertEquals(createdTeacher.getLastName(), getTeacher.getLastName());
        Assertions.assertEquals(createdTeacher.getEmail(), getTeacher.getEmail());
    }

    @Test
    void updateTeacherTest() {
        List<TeacherDto> allTeachers = teacherService.getAll();
        if (allTeachers.isEmpty()) return;

        Random random = new Random();
        int randomIndex = random.nextInt(allTeachers.size());
        Long someId = allTeachers.get(randomIndex).getId();

        TeacherDto teacherDto = new TeacherDto();
        teacherDto.setFirstName("update");
        teacherDto.setLastName("update");
        teacherDto.setEmail("updated@example.com");

        TeacherDto updatedTeacher = teacherService.updateTeacher(someId, teacherDto);
        Assertions.assertNotNull(updatedTeacher);
        Assertions.assertEquals(someId, updatedTeacher.getId());
        Assertions.assertEquals(teacherDto.getFirstName(), updatedTeacher.getFirstName());
        Assertions.assertEquals(teacherDto.getLastName(), updatedTeacher.getLastName());
        Assertions.assertEquals(teacherDto.getEmail(), updatedTeacher.getEmail());

        TeacherDto checkTeacher = teacherService.getById(someId);
        Assertions.assertNotNull(checkTeacher);
        Assertions.assertEquals(updatedTeacher.getId(), checkTeacher.getId());
        Assertions.assertEquals(updatedTeacher.getFirstName(), checkTeacher.getFirstName());
        Assertions.assertEquals(updatedTeacher.getLastName(), checkTeacher.getLastName());
        Assertions.assertEquals(updatedTeacher.getEmail(), checkTeacher.getEmail());
    }

    @Test
    void deleteTeacherTest() {
        List<TeacherDto> allTeachers = teacherService.getAll();
        if (allTeachers.isEmpty()) return;

        Random random = new Random();
        int randomIndex = random.nextInt(allTeachers.size());
        Long someId = allTeachers.get(randomIndex).getId();

        Assertions.assertTrue(teacherService.deleteTeacher(someId));

        TeacherDto teacherDto = teacherService.getById(someId);
        Assertions.assertNull(teacherDto);
    }
}