package com.example.endtermm;

import com.example.endtermm.dto.TeacherDto;
import com.example.endtermm.entity.Teacher;
import com.example.endtermm.mapper.TeacherMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class TeacherMapperTest {

    @Autowired
    private TeacherMapper teacherMapper;

    @Test
    void convertEntityToDtoTest() {

        com.example.endtermm.entity.Teacher entityTeacher = new com.example.endtermm.entity.Teacher(1L, "Azamat", "Serek", "azamat@example.com");

        TeacherDto dtoTeacher = teacherMapper.toDto(entityTeacher);

        Assertions.assertNotNull(dtoTeacher);

        Assertions.assertNotNull(dtoTeacher.getId());
        Assertions.assertNotNull(dtoTeacher.getFirstName());
        Assertions.assertNotNull(dtoTeacher.getLastName());
        Assertions.assertNotNull(dtoTeacher.getEmail());

        Assertions.assertEquals(entityTeacher.getId(), dtoTeacher.getId());
        Assertions.assertEquals(entityTeacher.getFirstName(), dtoTeacher.getFirstName());
        Assertions.assertEquals(entityTeacher.getLastName(), dtoTeacher.getLastName());
        Assertions.assertEquals(entityTeacher.getEmail(), dtoTeacher.getEmail());
    }

    @Test
    void convertDtoToEntityTest() {

        TeacherDto dtoTeacher = new TeacherDto(1L, "Azamat", "Serek", "azamat@example.com");

        com.example.endtermm.entity.Teacher entityTeacher = teacherMapper.toEntity(dtoTeacher);

        Assertions.assertNotNull(entityTeacher);

        Assertions.assertNotNull(entityTeacher.getId());
        Assertions.assertNotNull(entityTeacher.getFirstName());
        Assertions.assertNotNull(entityTeacher.getLastName());
        Assertions.assertNotNull(entityTeacher.getEmail());

        Assertions.assertEquals(dtoTeacher.getId(), entityTeacher.getId());
        Assertions.assertEquals(dtoTeacher.getFirstName(), entityTeacher.getFirstName());
        Assertions.assertEquals(dtoTeacher.getLastName(), entityTeacher.getLastName());
        Assertions.assertEquals(dtoTeacher.getEmail(), entityTeacher.getEmail());
    }

    @Test
    void convertListEntityToListDtoTest() {

        List<com.example.endtermm.entity.Teacher> entityList = new ArrayList<>();
        entityList.add(new com.example.endtermm.entity.Teacher(1L, "Azamat", "Serek", "azamat@example.com"));
        entityList.add(new com.example.endtermm.entity.Teacher(2L, "Nurlan", "Zholumbek", "nurlan@example.com"));
        entityList.add(new com.example.endtermm.entity.Teacher(3L, "Gulim", "Zhambolatkuzy", "gulim@example.com"));

        List<TeacherDto> dtoList = teacherMapper.toDtoList(entityList);

        Assertions.assertNotNull(dtoList);
        Assertions.assertNotEquals(0, dtoList.size());
        Assertions.assertEquals(entityList.size(), dtoList.size());

        for (int i = 0; i < entityList.size(); i++) {
            com.example.endtermm.entity.Teacher entityTeacher = entityList.get(i);
            TeacherDto dtoTeacher = teacherMapper.toDto(entityTeacher);

            Assertions.assertNotNull(dtoTeacher);
            Assertions.assertNotNull(dtoTeacher.getId());
            Assertions.assertNotNull(dtoTeacher.getFirstName());
            Assertions.assertNotNull(dtoTeacher.getLastName());
            Assertions.assertNotNull(dtoTeacher.getEmail());

            Assertions.assertEquals(entityTeacher.getId(), dtoTeacher.getId());
            Assertions.assertEquals(entityTeacher.getFirstName(), dtoTeacher.getFirstName());
            Assertions.assertEquals(entityTeacher.getLastName(), dtoTeacher.getLastName());
            Assertions.assertEquals(entityTeacher.getEmail(), dtoTeacher.getEmail());
        }
    }

}
