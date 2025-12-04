DROP TABLE banner;

CREATE TABLE banner(
    id SERIAL PRIMARY KEY,
    x double precision not null,
    y double precision not null,
    heigth double precision not null,
    width double precision not null,
    text varchar(256)
);
