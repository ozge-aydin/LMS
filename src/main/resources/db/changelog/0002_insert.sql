--liquibase formatted sql
--changeset admin:002-some-name

--profile_types (manuel ID veriyoruz)
INSERT INTO profile_types (id, name) VALUES
(1, 'STUDENT'),
(2, 'TEACHER'),
(0, 'ADMIN');

-- brands
INSERT INTO brands (name, code) VALUES
                                    ('Acme Education', 'krm1'),
                                    ('Bright Future Academy', 'krm2');

-- organizations
INSERT INTO organizations (name, brand_id) VALUES
                                               ('Acme Primary School', (SELECT id FROM brands WHERE code = 'krm1')),
                                               ('Bright Future High', (SELECT id FROM brands WHERE code = 'krm2'));

-- classrooms
INSERT INTO classrooms (name, organization_id) VALUES
                                                   ('1A', (SELECT id FROM organizations WHERE name = 'Acme Primary School')),
                                                   ('10B', (SELECT id FROM organizations WHERE name = 'Bright Future High'));

-- courses
INSERT INTO courses (name, image_url) VALUES
                                          ('Matematik', 'https://example.com/images/math.png'),
                                          ('İngilizce', 'https://example.com/images/english.png');

-- users
INSERT INTO users (email, password, first_name, last_name, profile_id, organization_id, classroom_id) VALUES
                                                                                                          ('student1@example.com', '$2a$10$B9LCZ5PEuiznmldrHskocOPKWiS9DH.InMfOJh5zXfKQVLzoz2co6', 'Oktay', 'Aydın', 1, (SELECT id FROM organizations WHERE name = 'Acme Primary School'), (SELECT id FROM classrooms WHERE name = '1A')),
                                                                                                          ('teacher1@example.com', '$2a$10$B9LCZ5PEuiznmldrHskocOPKWiS9DH.InMfOJh5zXfKQVLzoz2co6', 'Ceren', 'Ece', 2, (SELECT id FROM organizations WHERE name = 'Bright Future High'), NULL),
                                                                                                          ('admin@example.com', '$2a$10$B9LCZ5PEuiznmldrHskocOPKWiS9DH.InMfOJh5zXfKQVLzoz2co6', 'Admin', 'Admin', 0, null, NULL);


-- course_assignments
INSERT INTO course_assignments (course_id, classroom_id) VALUES
                                                             ((SELECT id FROM courses WHERE name = 'Matematik'), (SELECT id FROM classrooms WHERE name = '1A')),
                                                             ((SELECT id FROM courses WHERE name = 'İngilizce'), (SELECT id FROM classrooms WHERE name = '10B'));

-- teacher_classroom_assignments
INSERT INTO teacher_classroom_assignments (teacher_id, classroom_id) VALUES
                                                                         ((SELECT id FROM users WHERE email = 'teacher1@example.com'), (SELECT id FROM classrooms WHERE name = '10B')),
                                                                         ((SELECT id FROM users WHERE email = 'teacher1@example.com'), (SELECT id FROM classrooms WHERE name = '1A'));