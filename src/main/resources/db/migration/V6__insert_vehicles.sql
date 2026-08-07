INSERT INTO vehicles
(model_id, color_id, fuel_id, type_id, transmission_id, function_id, condition_id,
 power, engine_capacity, license_plate, price, km,
 first_registration_date, description, doors, reserved)
VALUES (1, 1, 1, 1, 1, 2, 3,
        286, 3200, '4832FJK', 18000, 185000,
        '1998-05-12',
        'Clásico deportivo alemán bien conservado',
        2, false),

       (3, 2, 2, 2, 1, 1, 2,
        101, 1600, '7291GTR', 9500, 210000,
        '2001-09-23',
        'Compacto fiable para uso diario',
        3, false),

       (5, 3, 2, 3, 2, 1, 2,
        163, 2700, '1548KLM', 8700, 240000,
        '2003-03-17',
        'SUV amplio y cómodo',
        5, false),

       (7, 4, 2, 4, 1, 3, 2,
        173, 4200, '9023BVC', 22000, 160000,
        '2006-11-02',
        'Vehículo robusto para cualquier terreno',
        5, false),

       (24, 6, 1, 5, 2, 1, 2,
        200, 2000, '4741KCD', 24500, 140000,
        '2017-08-04',
        'Berlina 4 puertas en perfectas condiciones',
        4, false);