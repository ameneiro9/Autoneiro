-- BRANDS

INSERT INTO brands (id, name, country)
VALUES (1, 'BMW', 'Germany'),
       (2, 'Audi', 'Germany'),
       (3, 'Mercedes', 'Germany'),
       (4, 'Toyota', 'Japan'),
       (5, 'Ford', 'USA'),
       (6, 'Volkswagen', 'Germany'),
       (7, 'Nissan', 'Japan'),
       (8, 'Tesla', 'USA'),
       (9, 'Renault', 'France'),
       (10, 'Hyundai', 'South Korea'),
       (11, 'Kia', 'South Korea'),
       (12, 'Mazda', 'Japan'),
       (13, 'Peugeot', 'France'),
       (14, 'Skoda', 'Czech Republic'),
       (15, 'Cupra', 'Spain'),
       (16, 'Alfa Romeo', 'Italy'),
       (17, 'Seat', 'Spain'),
       (18, 'Honda', 'Japan');


-- MODELS

INSERT INTO models (id, name, brand_id)
VALUES (1, 'M3 E36', 1),
       (2, '320d', 1),
       (3, 'A3', 2),
       (4, 'A6', 2),
       (5, 'ML 270', 3),
       (6, 'A180', 3),
       (7, 'Land Cruiser', 4),
       (8, 'Prius', 4),
       (9, 'Focus ST', 5),
       (10, 'Ranger', 5),
       (11, 'Passat', 6),
       (12, 'Tiguan', 6),
       (13, 'Qashqai', 7),
       (14, 'Model S', 8),
       (15, 'Model 3', 8),
       (16, 'Clio', 9),
       (17, 'Megane RS', 9),
       (18, 'Tucson', 10),
       (19, 'Sportage', 11),
       (20, 'MX-5', 12),
       (21, 'Partner', 13),
       (22, 'Octavia', 14),
       (23, 'Formentor', 15),
       (24, 'Giulia', 16),
       (25, 'Cordoba', 17),
       (26, 'Inca', 17),
       (27, 'Corolla Hybrid', 4),
       (28, 'CR-V Hybrid', 18),
       (29, 'Leaf', 7);


-- COLORS

INSERT INTO colors (id, name)
VALUES (1, 'Black'),
       (2, 'Silver'),
       (3, 'Gray'),
       (4, 'Green'),
       (5, 'Blue'),
       (6, 'White'),
       (7, 'Red'),
       (8, 'Yellow'),
       (9, 'Orange'),
       (10, 'Matte Gray');


-- FUELS

INSERT INTO fuels (id, name)
VALUES (1, 'GASOLINE'),
       (2, 'DIESEL'),
       (3, 'ELECTRIC'),
       (4, 'HYBRID');


-- TRANSMISSIONS

INSERT INTO transmissions (id, name)
VALUES (1, 'MANUAL'),
       (2, 'AUTOMATIC');


-- TYPES

INSERT INTO types (id, name)
VALUES (1, 'COUPE'),
       (2, 'HATCHBACK'),
       (3, 'SUV'),
       (4, 'ALL_TERRAIN'),
       (5, 'SEDAN'),
       (6, 'VAN');


-- FUNCTIONS

INSERT INTO functions (id, name)
VALUES (1, 'UTILITY'),
       (2, 'RACING'),
       (3, 'WORK'),
       (4, 'LUXURY');


-- CONDITIONS

INSERT INTO conditions (id, name)
VALUES (1, 'NEW'),
       (2, 'USED'),
       (3, 'CLASSIC');