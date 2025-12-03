package com.example.endtermm;

import com.example.endtermm.dto.StudentDto;
import com.example.endtermm.entity.Student;
import com.example.endtermm.entity.Teacher;
import com.example.endtermm.mapper.StudentMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class StudentMapperTest {

    @Autowired
    private StudentMapper studentMapper;

    @Test
    void convertEntityToDtoTest() {

        com.example.endtermm.entity.Teacher teacher = new com.example.endtermm.entity.Teacher(1L, "Azamat", "Serek", "azamat@example.com");
        com.example.endtermm.entity.Student student = new com.example.endtermm.entity.Student(1L, "Zhaniya", "Abuova", teacher);

        StudentDto dto = studentMapper.toDto(student);
        Assertions.assertNotNull(dto);

        Assertions.assertNotNull(dto.getId());
        Assertions.assertNotNull(dto.getFirstName());
        Assertions.assertNotNull(dto.getLastName());
        Assertions.assertNotNull(dto.getTeacherId());

        Assertions.assertEquals(student.getId(), dto.getId());
        Assertions.assertEquals(student.getFirstName(), dto.getFirstName());
        Assertions.assertEquals(student.getLastName(), dto.getLastName());
        Assertions.assertEquals(student.getTeacher().getId(), dto.getTeacherId());
    }

    @Test
    void convertDtoToEntityTest() {

        StudentDto dto = new StudentDto(1L, "Zhaniya", "Abuova", 1L);

        com.example.endtermm.entity.Student entity = studentMapper.toEntity(dto);

        Assertions.assertNotNull(entity);

        Assertions.assertNotNull(entity.getId());
        Assertions.assertNotNull(entity.getFirstName());
        Assertions.assertNotNull(entity.getLastName());
        Assertions.assertNotNull(entity.getTeacher());

        Assertions.assertEquals(dto.getId(), entity.getId());
        Assertions.assertEquals(dto.getFirstName(), entity.getFirstName());
        Assertions.assertEquals(dto.getLastName(), entity.getLastName());
        Assertions.assertEquals(dto.getTeacherId(), entity.getTeacher().getId());
    }

    @Test
    void convertListEntityToListDtoTest() {

        com.example.endtermm.entity.Teacher teacher = new com.example.endtermm.entity.Teacher(1L, "Azamat", "Serek", "azamat@example.com");

        List<com.example.endtermm.entity.Student> entityList = new ArrayList<>();
        entityList.add(new com.example.endtermm.entity.Student(1L, "Zhaniya", "Abuova", teacher));
        entityList.add(new com.example.endtermm.entity.Student(2L, "Abdulla", "Bayiandiev", teacher));
        entityList.add(new com.example.endtermm.entity.Student(3L, "Akerke", "Bectasova", teacher));

        List<StudentDto> dtoList = studentMapper.toDtoList(entityList);

        Assertions.assertNotNull(dtoList);
        Assertions.assertNotEquals(0, dtoList.size());
        Assertions.assertEquals(entityList.size(), dtoList.size());

        for (int i = 0; i < entityList.size(); i++) {
            com.example.endtermm.entity.Student entity = entityList.get(i);
            StudentDto dto = studentMapper.toDto(entity);

            Assertions.assertNotNull(dto);
            Assertions.assertNotNull(dto.getId());
            Assertions.assertNotNull(dto.getFirstName());
            Assertions.assertNotNull(dto.getLastName());
            Assertions.assertNotNull(dto.getTeacherId());

            Assertions.assertEquals(entity.getId(), dto.getId());
            Assertions.assertEquals(entity.getFirstName(), dto.getFirstName());
            Assertions.assertEquals(entity.getLastName(), dto.getLastName());
            Assertions.assertEquals(entity.getTeacher().getId(), dto.getTeacherId());
        }
    }

}
