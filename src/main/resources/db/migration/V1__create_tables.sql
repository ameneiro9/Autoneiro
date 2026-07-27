/*Creacion de tabla vehiculos.*/

CREATE TYPE TypeCar as ENUM ('SEDAN', 'HATCHBACK', 'SUV', 'ALL_TERRAIN', 'COUPE', 'VAN');
CREATE TYPE FuelCar as ENUM ('GASOLINE', 'DIESEL', 'ELECTRIC', 'HYBRID');
CREATE TYPE TransmissionCar as ENUM ('MANUAL', 'AUTOMATIC');
CREATE TYPE FunctionCar as ENUM ('WORK', 'UTILITY', 'RACING', 'LUXURY');

Create table vehicles
(
    id              INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    brand           VARCHAR(50)      NOT NULL,
    model           VARCHAR(50)      NOT NULL,
    power           INTEGER          NOT NULL,
    engine_capacity INTEGER          NOT NULL,
    license_plate   VARCHAR(7)       NOT NULL UNIQUE,
    price           DOUBLE PRECISION NOT NULL,
    km              INTEGER          NOT NULL,
    date_created    DATE             NOT NULL,
    color           VARCHAR(20)      NOT NULL,
    description     VARCHAR(100),
    doors           SMALLINT         NOT NULL,
    reserved        BOOLEAN DEFAULT FALSE,
    type            VARCHAR(30)      NOT NULL,
    fuel            VARCHAR(30)      NOT NULL,
    transmission    VARCHAR(30)      NOT NULL,
    function        VARCHAR(30)      NOT NULL
);

/*Creacion de tabla favoritos.*/
CREATE table users
(
    id       INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(50) NOT NULL,
    name     VARCHAR(50) NOT NULL,
    dni      VARCHAR(9)  NOT NULL,
    phone    INTEGER     NOT NULL,
    email    VARCHAR(50) NOT NULL,
    role     VARCHAR(20) NOT NULL
);

/*Creacion de tabla favoritos.*/
CREATE TABLE favourite_vehicles
(
    user_id    INTEGER NOT NULL REFERENCES users (id),
    vehicle_id INTEGER NOT NULL REFERENCES vehicles (id),
    PRIMARY KEY (user_id, vehicle_id)
);