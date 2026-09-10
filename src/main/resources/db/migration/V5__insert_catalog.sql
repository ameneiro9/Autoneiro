-- BRANDS

INSERT INTO brands (id, name, country)
VALUES (1, 'Toyota', 'Japan'),
       (2, 'Volkswagen', 'Germany'),
       (3, 'Ford', 'United States'),
       (4, 'BMW', 'Germany'),
       (5, 'Mercedes-Benz', 'Germany'),
       (6, 'Audi', 'Germany'),
       (7, 'Hyundai', 'South Korea'),
       (8, 'Kia', 'South Korea'),
       (9, 'Renault', 'France'),
       (10, 'Peugeot', 'France'),
       (11, 'Citroen', 'France'),
       (12, 'Nissan', 'Japan'),
       (13, 'Honda', 'Japan'),
       (14, 'Mazda', 'Japan'),
       (15, 'Tesla', 'United States'),
       (16, 'Seat', 'Spain'),
       (17, 'Skoda', 'Czech Republic'),
       (18, 'Opel', 'Germany'),
       (19, 'Fiat', 'Italy'),
       (20, 'Volvo', 'Sweden'),
       (21, 'Land Rover', 'United Kingdom'),
       (22, 'Porsche', 'Germany'),
       (23, 'Alfa Romeo', 'Italy'),
       (24, 'Cupra', 'Spain'),
       (25, 'Jeep', 'United States'),
       (26, 'Dacia', 'Romania'),
       (27, 'Mitsubishi', 'Japan'),
       (28, 'Subaru', 'Japan'),
       (29, 'Lexus', 'Japan'),
       (30, 'Mini', 'United Kingdom');


-- MODELS

INSERT INTO models (id, name, brand_id)
VALUES -- Toyota
       (1, 'Yaris', 1),
       (2, 'Corolla', 1),
       (3, 'Camry', 1),
       (4, 'RAV4', 1),
       (5, 'Land Cruiser', 1),

-- Volkswagen
       (6, 'Polo', 2),
       (7, 'Golf', 2),
       (8, 'Passat', 2),
       (9, 'Tiguan', 2),
       (10, 'Touareg', 2),

-- Ford
       (11, 'Fiesta', 3),
       (12, 'Focus', 3),
       (13, 'Kuga', 3),
       (14, 'Mustang', 3),
       (15, 'Ranger', 3),

-- BMW
       (16, 'Serie 1', 4),
       (17, 'Serie 3', 4),
       (18, 'Serie 5', 4),
       (19, 'X1', 4),
       (20, 'X3', 4),
       (21, 'M3', 4),

-- Mercedes-Benz
       (22, 'Clase A', 5),
       (23, 'Clase C', 5),
       (24, 'Clase E', 5),
       (25, 'GLA', 5),
       (26, 'GLC', 5),

-- Audi
       (27, 'A1', 6),
       (28, 'A3', 6),
       (29, 'A4', 6),
       (30, 'A6', 6),
       (31, 'Q3', 6),
       (32, 'Q5', 6),

-- Hyundai
       (33, 'i20', 7),
       (34, 'i30', 7),
       (35, 'Tucson', 7),
       (36, 'Kona', 7),

-- Kia
       (37, 'Rio', 8),
       (38, 'Ceed', 8),
       (39, 'Sportage', 8),
       (40, 'Sorento', 8),

-- Renault
       (41, 'Clio', 9),
       (42, 'Megane', 9),
       (43, 'Captur', 9),
       (44, 'Austral', 9),

-- Peugeot
       (45, '208', 10),
       (46, '308', 10),
       (47, '3008', 10),
       (48, '5008', 10),

-- Citroen
       (49, 'C3', 11),
       (50, 'C4', 11),
       (51, 'C5 Aircross', 11),

-- Nissan
       (52, 'Micra', 12),
       (53, 'Qashqai', 12),
       (54, 'X-Trail', 12),
       (55, 'Juke', 12),

-- Honda
       (56, 'Civic', 13),
       (57, 'Accord', 13),
       (58, 'CR-V', 13),

-- Mazda
       (59, 'Mazda 2', 14),
       (60, 'Mazda 3', 14),
       (61, 'CX-5', 14),
       (62, 'MX-5', 14),

-- Tesla
       (63, 'Model 3', 15),
       (64, 'Model S', 15),
       (65, 'Model X', 15),
       (66, 'Model Y', 15),

-- Seat
       (67, 'Ibiza', 16),
       (68, 'Leon', 16),
       (69, 'Ateca', 16),
       (70, 'Arona', 16),

-- Skoda
       (71, 'Fabia', 17),
       (72, 'Octavia', 17),
       (73, 'Superb', 17),
       (74, 'Karoq', 17),
       (75, 'Kodiaq', 17),

-- Opel
       (76, 'Corsa', 18),
       (77, 'Astra', 18),
       (78, 'Insignia', 18),
       (79, 'Grandland', 18),

-- Fiat
       (80, '500', 19),
       (81, 'Panda', 19),
       (82, 'Tipo', 19),

-- Volvo
       (83, 'XC40', 20),
       (84, 'XC60', 20),
       (85, 'S60', 20),

-- Land Rover
       (86, 'Range Rover Evoque', 21),
       (87, 'Discovery', 21),
       (88, 'Defender', 21),

-- Porsche
       (89, '911', 22),
       (90, 'Cayenne', 22),
       (91, 'Macan', 22),

-- Alfa Romeo
       (92, 'Giulia', 23),
       (93, 'Stelvio', 23),
       (94, 'Tonale', 23),

-- Cupra
       (95, 'Formentor', 24),
       (96, 'Leon', 24),
       (97, 'Born', 24),

-- Jeep
       (98, 'Renegade', 25),
       (99, 'Compass', 25),
       (100, 'Wrangler', 25),

-- Dacia
       (101, 'Sandero', 26),
       (102, 'Duster', 26),

-- Mitsubishi
       (103, 'ASX', 27),
       (104, 'Outlander', 27),

-- Subaru
       (105, 'Impreza', 28),
       (106, 'Forester', 28),

-- Lexus
       (107, 'IS', 29),
       (108, 'NX', 29),
       (109, 'RX', 29),

-- Mini
       (110, 'Cooper', 30),
       (111, 'Countryman', 30);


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