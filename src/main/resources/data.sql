
-- Insert Magazines
-- Insert magazines into MAGAZINE table
-- INSERT INTO PUBLIC.MAGAZINE (ID, NAME, GENRE, PUBLISH_DATE) VALUES
--                                                      (1, 'Tech Today', 'TECHNOLOGY', '2024-01-15'),
--                                                      (2, 'Science Digest', 'SCIENCE', '2024-02-10'),
--                                                      (3, 'Literary World', 'LITERATURE', '2024-03-20'),
--                                                      (4, 'Global News', 'NEWS', '2024-04-05');
INSERT INTO PUBLIC.MAGAZINE ( NAME, GENRE, PUBLISH_DATE) VALUES
                                                     ( 'Tech Today', 'TECHNOLOGY', '2024-01-15'),
                                                     ( 'Science Digest', 'SCIENCE', '2024-02-10'),
                                                     ( 'Literary World', 'LITERATURE', '2024-03-20'),
                                                     ( 'Global News', 'NEWS', '2024-04-05'),
                                                     ( 'Global death', 'NEWS', '2024-04-05');



-- Insert authors into AUTHOR table
INSERT INTO PUBLIC.AUTHOR (NAME,GENDER, DATE_OF_BIRTH, NATIONALITY) VALUES
                                                                  ('Elon Musk', 'MALE', '1971-06-28', 'American'),
                                                                  ('Sheryl Sanderberg','FEMALE',  '1969-08-28', 'American'),
                                                                  ('Nadella Satya','MALE',  '1967-08-19', 'Indian'),
                                                                  ('Neil deGrasse Tyson', 'MALE', '1958-10-05', 'American'),
                                                                  ('Jane Goodall', 'FEMALE', '1934-04-03', 'British'),
                                                                  ('Margaret Atwood', 'FEMALE', '1939-11-18', 'Canadian'),
                                                                  ('Haruki Murakami','FEMALE',  '1949-01-12', 'Japanese'),
                                                                  ('Anderson Cooper','X',  '1967-06-03', 'American'),
                                                                  ('Christiane Amanpour','FEMALE',  '1958-01-12', 'British-Iranian'),
                                                                  ('Fareed Zakaria','MALE',  '1964-01-20', 'Indian-American'),
                                                                  ( 'Zakkaullah Baig','MALE', '1999-04-03', 'Afghanistan');

-- Insert articles into ARTICLE table
INSERT INTO PUBLIC.ARTICLE (TITLE, WORD_COUNT, MAGAZINE_ID) VALUES
                                                         ('AI Revolution', 2000, 1),   -- Tech Today
                                                         ('Quantum Computing', 1500, 1),   -- Tech Today
                                                         ('Space Exploration', 2200, 2),   -- Science Digest
                                                         ('Genetic Engineering', 1700, 2),  -- Science Digest
                                                         ('Postmodernism in Fiction', 1600, 3),  -- Literary World
                                                         ('Shakespeare in the 21st Century', 1900, 3),  -- Literary World
                                                         ('Global Economic Shifts', 1800, 4),   -- Global News
                                                         ('Climate Change Impact', 2000, 4),   -- Global News
                                                         ('Political Changes in 2024', 1500, 4),   -- Global News
                                                         ('destruction  2024', 1500, 5);

-- Link Articles and Authors (Many-to-Many)
-- Insert relationships between articles and authors into Article_Author table
INSERT INTO PUBLIC.Article_Author (ARTICLE_ID, AUTHOR_ID) VALUES
                                                       (1, 1),  -- Elon Musk writes AI Revolution
                                                       (2, 3),  -- Nadella Satya writes Quantum Computing
                                                       (3, 4),  -- Neil deGrasse Tyson writes Space Exploration
                                                       (4, 5),  -- Jane Goodall writes Genetic Engineering
                                                       (5, 6),  -- Margaret Atwood writes Postmodernism in Fiction
                                                       (6, 7),  -- Haruki Murakami writes Shakespeare in the 21st Century
                                                       (7, 8),  -- Anderson Cooper writes Global Economic Shifts
                                                       (8, 9),  -- Christiane Amanpour writes Climate Change Impact
                                                       (9, 10),-- Fareed Zakaria writes Political Changes in 2024
                                                       (9,11),  -- Fareed Zakaria writes Political Changes in 2024
                                                       (1,11);


