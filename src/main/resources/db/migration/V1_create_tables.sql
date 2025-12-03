CREATE TABLE teachers (
                          teacher_id BIGSERIAL PRIMARY KEY,
                          first_name VARCHAR(255) NOT NULL,
                          last_name VARCHAR(255) NOT NULL,
                          email VARCHAR(255) NOT NULL
);

CREATE TABLE students (
                          id BIGSERIAL PRIMARY KEY,
                          first_name VARCHAR(255) NOT NULL,
                          last_name VARCHAR(255) NOT NULL,
                          teacher_id BIGINT,
                          CONSTRAINT fk_students_teacher
                              FOREIGN KEY (teacher_id) REFERENCES teachers(teacher_id)
                                  ON DELETE SET NULL
);