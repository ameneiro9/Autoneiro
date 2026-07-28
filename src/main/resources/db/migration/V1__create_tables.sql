Create table vehicles
(
    id                      integer GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    model_id                integer          NOT NULL,
    power                   integer          NOT NULL,
    engine_capacity         integer          NOT NULL,
    license_plate           varchar(12)      NOT NULL UNIQUE,
    price                   double precision NOT NULL,
    km                      integer          NOT NULL,
    first_registration_date date             NOT NULL,
    description             varchar(100),
    doors                   smallint         NOT NULL,
    reserved                boolean DEFAULT false,
    color_id                integer          NOT NULL,
    type_id                 integer          NOT NULL,
    fuel_id                 integer          NOT NULL,
    transmission_id         integer          NOT NULL,
    function_id             integer          NOT NULL,
    condition_id            integer          NOT NULL
);

Create table users
(
    id       integer GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    username varchar(50) NOT NULL,
    password varchar(50) NOT NULL,
    name     varchar(50) NOT NULL,
    dni      varchar(9)  NOT NULL,
    phone    varchar(15) NOT NULL,
    email    varchar(50) NOT NULL,
    role_id  integer     NOT NULL
);

Create table brands
(
    id      integer PRIMARY KEY,
    name    varchar(30) NOT NULL,
    country varchar(30) NOT NULL
);

Create table models
(
    id       integer PRIMARY KEY,
    name     varchar(20) NOT NULL,
    brand_id integer     NOT NULL
);

Create table colors
(
    id   integer PRIMARY KEY,
    name varchar(30) NOT NULL
);

Create table fuels
(
    id   integer PRIMARY KEY,
    name varchar(15) NOT NULL
);

Create table transmissions
(
    id   integer PRIMARY KEY,
    name varchar(15) NOT NULL
);

Create table types
(
    id   integer PRIMARY KEY,
    name varchar(20) NOT NULL
);

Create table functions
(
    id   integer PRIMARY KEY,
    name varchar(20) NOT NULL
);

Create table conditions
(
    id   integer PRIMARY KEY,
    name varchar(15) NOT NULL
);

Create table favourite_vehicles
(
    user_id    integer NOT NULL,
    vehicle_id integer NOT NULL,
    PRIMARY KEY (user_id, vehicle_id)
);

Create table roles
(
    id   integer               NOT NULL,
    name character varying(15) NOT NULL,
    PRIMARY KEY (id)
);

Alter table models
    ADD CONSTRAINT fk_model_brand
        FOREIGN KEY (brand_id)
            REFERENCES brands (id);

Alter table vehicles
    ADD CONSTRAINT fk_vehicle_model
        FOREIGN KEY (model_id)
            REFERENCES models (id);

Alter table vehicles
    ADD CONSTRAINT fk_vehicle_color
        FOREIGN KEY (color_id)
            REFERENCES colors (id);

Alter table vehicles
    ADD CONSTRAINT fk_vehicle_fuel
        FOREIGN KEY (fuel_id)
            REFERENCES fuels (id);

Alter table vehicles
    ADD CONSTRAINT fk_vehicle_transmission
        FOREIGN KEY (transmission_id)
            REFERENCES transmissions (id);

Alter table vehicles
    ADD CONSTRAINT fk_vehicle_type
        FOREIGN KEY (type_id)
            REFERENCES types (id);

Alter table vehicles
    ADD CONSTRAINT fk_vehicle_function
        FOREIGN KEY (function_id)
            REFERENCES functions (id);

Alter table vehicles
    ADD CONSTRAINT fk_vehicle_condition
        FOREIGN KEY (condition_id)
            REFERENCES conditions (id);

Alter table favourite_vehicles
    ADD CONSTRAINT fk_fav_user
        FOREIGN KEY (user_id)
            REFERENCES users (id);

Alter table favourite_vehicles
    ADD CONSTRAINT fk_fav_vehicle
        FOREIGN KEY (vehicle_id)
            REFERENCES vehicles (id);

Alter table users
    ADD CONSTRAINT fk_users_role
        FOREIGN KEY (role_id)
            REFERENCES roles (id);