CREATE TABLE tasks (
    id SERIAL PRIMARY KEY,
    status VARCHAR(10) NOT NULL,
    name VARCHAR(100) NOT NULL,
    date DATE 
);