PRAGMA foreign_keys = ON;

BEGIN;

-- 1. Users (current semester is set later, since semesters need a user first)
INSERT INTO user (username) VALUES
  ('Jasmine'),
  ('Noa'),
  ('OliverK'),
  ('OliverM');

-- 2. Two semesters per user
INSERT INTO semester (name, user_fk)
SELECT s.name, u.id
FROM user u
CROSS JOIN (
  SELECT 'Semester 1' AS name
  UNION ALL
  SELECT 'Semester 2'
) s;

-- 3. Three courses per semester
WITH c(sem, number, name) AS (
  VALUES
    ('Semester 1', 'MAT101', 'Mathematics'),
    ('Semester 1', 'PRG101', 'Programming'),
    ('Semester 1', 'ENG101', 'English'),
    ('Semester 2', 'DBS201', 'Databases'),
    ('Semester 2', 'NET201', 'Networks'),
    ('Semester 2', 'PHY201', 'Physics')
)
INSERT INTO course (number, name, semester_fk)
SELECT c.number, c.name, s.id
FROM semester s
JOIN c ON c.sem = s.name;

-- 4. Four marks per course
WITH e(exam, weight) AS (
  VALUES
    ('Test 1',  1.0),
    ('Test 2',  1.0),
    ('Midterm', 2.0),
    ('Final',   3.0)
)
INSERT INTO mark (exam, mark, weight, course_fk)
SELECT e.exam,
       1 + (abs(random()) % 21) * 0.25,   -- 1.00 to 6.00 in 0.25 steps
       e.weight,
       c.id
FROM course c
CROSS JOIN e;

-- 5. Set each user's current semester to their Semester 2
UPDATE user
SET current_semester_fk = (
  SELECT s.id
  FROM semester s
  WHERE s.user_fk = user.id
    AND s.name = 'Semester 2'
);

COMMIT;