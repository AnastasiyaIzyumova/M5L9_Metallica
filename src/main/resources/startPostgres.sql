CREATE DATABASE m5l9;

CREATE TABLE IF NOT EXISTS users (
                                         id BIGSERIAL PRIMARY KEY,
                                         login VARCHAR(50),
                                         password VARCHAR(50)
);

INSERT INTO users(login, password) VALUES ( 'Tony Soprano', 'killEmAll');
INSERT INTO users(login, password) VALUES ( 'Christopher Moltisanti', 'goodOrBad');
INSERT INTO users(login, password) VALUES ( 'Silvio Dante', '123789456');
INSERT INTO users(login, password) VALUES ( 'Paulie Walnuts Gualtieri', 'iSawGhosts666');
INSERT INTO users(login, password) VALUES ( 'Adriana La Cerva', 'ohMyyyyyy');

INSERT INTO users(id, login, password) VALUES (10, 'add', 'qqq');

DROP TABLE users;