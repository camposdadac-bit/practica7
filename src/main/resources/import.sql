-- 1. CURSOS (IDs autogenerados: 1 = 1º DAM, 2 = 2º DAM, 3 = 1º DAW)
INSERT INTO curso (nombre, ciclo, aula, turno) VALUES ('1º DAM', 'Desarrollo de Aplicaciones Multiplataforma', 'A-101', 'MANANA');
INSERT INTO curso (nombre, ciclo, aula, turno) VALUES ('2º DAM', 'Desarrollo de Aplicaciones Multiplataforma', 'A-102', 'MANANA');
INSERT INTO curso (nombre, ciclo, aula, turno) VALUES ('1º DAW', 'Desarrollo de Aplicaciones Web', 'B-201', 'TARDE');

-- 2. MÓDULOS (IDs autogenerados: 1 a 6)
INSERT INTO modulo (nombre, codigo, horas_semanales, horas_totales, nivel_curso, optativo, activo) VALUES ('Programación', 'PROG', 8, 256, 'PRIMERO', false, true);
INSERT INTO modulo (nombre, codigo, horas_semanales, horas_totales, nivel_curso, optativo, activo) VALUES ('Bases de Datos', 'BBDD', 6, 192, 'PRIMERO', false, true);
INSERT INTO modulo (nombre, codigo, horas_semanales, horas_totales, nivel_curso, optativo, activo) VALUES ('Lenguajes de Marcas', 'LMSX', 4, 128, 'PRIMERO', false, true);
INSERT INTO modulo (nombre, codigo, horas_semanales, horas_totales, nivel_curso, optativo, activo) VALUES ('Acceso a Datos', 'ADAT', 6, 160, 'SEGUNDO', false, true);
INSERT INTO modulo (nombre, codigo, horas_semanales, horas_totales, nivel_curso, optativo, activo) VALUES ('Desarrollo de Interfaces', 'DINT', 6, 160, 'SEGUNDO', false, true);
INSERT INTO modulo (nombre, codigo, horas_semanales, horas_totales, nivel_curso, optativo, activo) VALUES ('Programación Multimedia', 'PMDM', 5, 130, 'SEGUNDO', true, true);

-- 3. ALUMNOS (10 alumnos repartidos entre los cursos 1, 2 y 3)
INSERT INTO alumno (nombre, apellidos, email, nota_media_curso_anterior, id_curso) VALUES ('Lucía', 'García Pérez', 'lucia.gp@email.com', 8.50, 1);
INSERT INTO alumno (nombre, apellidos, email, nota_media_curso_anterior, id_curso) VALUES ('Carlos', 'Martínez Ruiz', 'carlos.mr@email.com', 6.75, 1);
INSERT INTO alumno (nombre, apellidos, email, nota_media_curso_anterior, id_curso) VALUES ('Ana', 'López Gómez', 'ana.lg@email.com', 9.10, 1);
INSERT INTO alumno (nombre, apellidos, email, nota_media_curso_anterior, id_curso) VALUES ('David', 'Fernández Vega', 'david.fv@email.com', 7.25, 1);
INSERT INTO alumno (nombre, apellidos, email, nota_media_curso_anterior, id_curso) VALUES ('Elena', 'Sánchez Ortiz', 'elena.so@email.com', 5.90, 2);
INSERT INTO alumno (nombre, apellidos, email, nota_media_curso_anterior, id_curso) VALUES ('Javier', 'Romero Díaz', 'javier.rd@email.com', 7.80, 2);
INSERT INTO alumno (nombre, apellidos, email, nota_media_curso_anterior, id_curso) VALUES ('Marta', 'Navarro Gil', 'marta.ng@email.com', 8.95, 2);
INSERT INTO alumno (nombre, apellidos, email, nota_media_curso_anterior, id_curso) VALUES ('Pablo', 'Torres Molina', 'pablo.tm@email.com', 6.40, 2);
INSERT INTO alumno (nombre, apellidos, email, nota_media_curso_anterior, id_curso) VALUES ('Sofía', 'Castro Serrano', 'sofia.cs@email.com', 8.15, 3);
INSERT INTO alumno (nombre, apellidos, email, nota_media_curso_anterior, id_curso) VALUES ('Hugo', 'Morales Blanco', 'hugo.mb@email.com', 7.05, 3);

-- 4. ASOCIACIONES CURSO - MÓDULO (12 asociaciones en la tabla intermedia curso_modulo)
-- 1º DAM (id_curso = 1) tiene Programación (1), Bases de Datos (2) y Lenguajes de Marcas (3)
INSERT INTO curso_modulo (id_curso, id_modulo) VALUES (1, 1);
INSERT INTO curso_modulo (id_curso, id_modulo) VALUES (1, 2);
INSERT INTO curso_modulo (id_curso, id_modulo) VALUES (1, 3);

-- 2º DAM (id_curso = 2) tiene Acceso a Datos (4), Desarrollo de Interfaces (5), Prog. Multimedia (6) y repite Bases de Datos (2) para comprobar N:M
INSERT INTO curso_modulo (id_curso, id_modulo) VALUES (2, 4);
INSERT INTO curso_modulo (id_curso, id_modulo) VALUES (2, 5);
INSERT INTO curso_modulo (id_curso, id_modulo) VALUES (2, 6);
INSERT INTO curso_modulo (id_curso, id_modulo) VALUES (2, 2);

-- 1º DAW (id_curso = 3) comparte Programación (1), Bases de Datos (2), Lenguajes de Marcas (3), Desarrollo de Interfaces (5) y Acceso a Datos (4)
INSERT INTO curso_modulo (id_curso, id_modulo) VALUES (3, 1);
INSERT INTO curso_modulo (id_curso, id_modulo) VALUES (3, 2);
INSERT INTO curso_modulo (id_curso, id_modulo) VALUES (3, 3);
INSERT INTO curso_modulo (id_curso, id_modulo) VALUES (3, 5);
INSERT INTO curso_modulo (id_curso, id_modulo) VALUES (3, 4);