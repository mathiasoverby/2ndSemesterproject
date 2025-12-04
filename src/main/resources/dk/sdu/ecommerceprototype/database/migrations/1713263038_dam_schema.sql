
create table IF NOT EXISTS media
(
    id         uuid primary key,
    name       varchar(256) not null,
    mime_typ   varchar(256) not null,
    created_at timestamp    not null,
    uri        varchar(256) not null
);

CREATE TABLE IF NOT EXISTS ProductMedia
(
    id         serial PRIMARY KEY,
    product_id integer NOT NULL REFERENCES Product(id),
    media_id uuid    NOT NULL REFERENCES media (id)
);

CREATE TABLE IF NOT EXISTS Attributes
(
    id serial PRIMARY KEY,
    media_id uuid references media(id) not null ,
    attribute_value varchar(256) not null
);
CREATE TABLE IF NOT EXISTS MediaFolder
(
    id serial primary key,
    parent_id integer references MediaFolder(id),
    name varchar(256) not null
);


ALTER TABLE media add column folder_id integer references MediaFolder(id);

CREATE unique index MediaProductID on productmedia using btree(product_id, media_id)
