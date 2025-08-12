--liquibase formatted sql
--changeset admin:001-some-name

--UUID oluşturmak için
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- profile_types (id INT - manuel verilecek, sequence'e gerek yok)
CREATE TABLE profile_types (
                               id INT PRIMARY KEY,
                               name TEXT NOT NULL
);

-- brands
CREATE TABLE brands (
                        id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                        name TEXT NOT NULL,
                        code TEXT UNIQUE
);

-- organizations
CREATE TABLE organizations (
                               id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                               name TEXT NOT NULL,
                               brand_id UUID REFERENCES brands(id)
);

-- classrooms
CREATE TABLE classrooms (
                            id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                            name TEXT NOT NULL,
                            organization_id UUID REFERENCES organizations(id)
);

-- courses
CREATE TABLE courses (
                         id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                         name TEXT NOT NULL,
                         image_url TEXT
);

-- users
CREATE TABLE users (
                       id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                       email TEXT NOT NULL UNIQUE,
                       password TEXT NOT NULL,
                       first_name TEXT NOT NULL,
                       last_name TEXT NOT NULL,
                       profile_id INT REFERENCES profile_types(id),
                       organization_id UUID REFERENCES organizations(id),
                       classroom_id UUID REFERENCES classrooms(id) -- sadece öğrenciler için, opsiyonel
);

-- course_assignments
CREATE TABLE course_assignments (
                                    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                                    course_id UUID REFERENCES courses(id),
                                    classroom_id UUID REFERENCES classrooms(id)
);

-- teacher_classroom_assignments
CREATE TABLE teacher_classroom_assignments (
                                               id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
                                               teacher_id UUID REFERENCES users(id),
                                               classroom_id UUID REFERENCES classrooms(id)
);

----audit_event
CREATE TABLE audit_event (
                             id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                             event_type VARCHAR(255) NOT NULL,
                             event_date TIMESTAMP WITHOUT TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                             entity_name VARCHAR(50),
                             entity_id VARCHAR,
                             event_author UUID NOT NULL,
                             description VARCHAR(4000),
                             CONSTRAINT fk_event_author FOREIGN KEY (event_author) REFERENCES users(id)
);

