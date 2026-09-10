INSERT INTO vehicles
(model_id, color_id, fuel_id, type_id, transmission_id, function_id, condition_id,
 power, engine_capacity, license_plate, price, km,
 first_registration_date, description, doors, reserved)
VALUES

-- Toyota Corolla
(2, 6, 3, 5, 2, 1, 2,
 122, 1800, '1023ABC', 21000, 55000,
 '2020-04-15',
 'Híbrido económico ideal para ciudad y carretera',
 5, false),

-- Toyota RAV4
(4, 5, 3, 3, 2, 1, 2,
 218, 2500, '2034BCD', 32000, 43000,
 '2021-06-20',
 'SUV híbrido amplio y eficiente',
 5, false),

-- VW Golf
(7, 2, 1, 2, 1, 2, 2,
 150, 1500, '3045CDE', 22000, 60000,
 '2019-03-11',
 'Compacto deportivo muy equilibrado',
 5, false),

-- VW Tiguan
(9, 6, 2, 3, 2, 1, 2,
 150, 2000, '4056DEF', 27000, 75000,
 '2018-09-18',
 'SUV familiar con gran equipamiento',
 5, false),

-- Ford Mustang
(14, 7, 1, 1, 2, 2, 2,
 450, 5000, '5067EFG', 48000, 35000,
 '2020-02-25',
 'Deportivo americano de altas prestaciones',
 2, false),

-- Ford Focus
(12, 5, 1, 2, 1, 1, 2,
 125, 1200, '6178FGH', 14500, 90000,
 '2017-05-14',
 'Compacto fiable y económico',
 5, false),

-- BMW Serie 3
(17, 3, 2, 5, 2, 4, 2,
 190, 2000, '7289GHI', 29000, 80000,
 '2018-11-30',
 'Berlina premium para largos viajes',
 4, false),

-- BMW X3
(20, 6, 2, 3, 2, 4, 2,
 190, 2000, '8390HIJ', 35000, 65000,
 '2021-01-12',
 'SUV premium deportivo',
 5, false),

-- Mercedes Clase C
(23, 2, 2, 5, 2, 4, 2,
 194, 2000, '9401IJK', 39000, 50000,
 '2020-07-22',
 'Berlina premium confortable',
 4, false),

-- Mercedes GLC
(26, 6, 2, 3, 2, 4, 2,
 245, 2000, '0512JKL', 45000, 42000,
 '2022-03-10',
 'SUV premium con gran tecnología',
 5, false),

-- Audi A3
(28, 1, 1, 2, 2, 1, 2,
 150, 1400, '1623KLM', 24000, 70000,
 '2019-10-05',
 'Compacto premium alemán',
 5, false),

-- Audi Q5
(32, 6, 2, 3, 2, 4, 2,
 204, 2000, '2734LMN', 42000, 45000,
 '2021-08-19',
 'SUV premium cómodo y potente',
 5, false),

-- Hyundai Tucson
(35, 5, 3, 3, 2, 1, 2,
 180, 1600, '3845MNO', 28000, 30000,
 '2022-04-14',
 'SUV híbrido moderno',
 5, false),

-- Kia Sportage
(39, 6, 3, 3, 2, 1, 2,
 180, 1600, '4956NOP', 27000, 35000,
 '2021-12-01',
 'SUV familiar eficiente',
 5, false),

-- Renault Megane
(42, 7, 1, 2, 1, 2, 2,
 140, 1400, '5067OPQ', 17000, 80000,
 '2018-05-20',
 'Compacto deportivo francés',
 5, false),

-- Peugeot 3008
(47, 6, 2, 3, 2, 1, 2,
 130, 1500, '6178PQR', 23000, 60000,
 '2020-09-09',
 'SUV confortable y eficiente',
 5, false),

-- Nissan Qashqai
(53, 5, 2, 3, 1, 1, 2,
 150, 1600, '7289QRS', 20000, 90000,
 '2018-02-15',
 'SUV urbano muy vendido',
 5, false),

-- Honda Civic
(56, 7, 1, 2, 1, 2, 2,
 182, 1500, '8390RST', 26000, 40000,
 '2021-06-08',
 'Compacto deportivo japonés',
 5, false),

-- Mazda MX5
(62, 8, 1, 1, 1, 2, 2,
 132, 1500, '9401STU', 23000, 35000,
 '2020-05-11',
 'Roadster ligero y divertido',
 2, false),

-- Tesla Model 3
(63, 1, 4, 5, 2, 4, 2,
 350, 0, '0512TUV', 38000, 50000,
 '2021-09-20',
 'Vehículo eléctrico de gran autonomía',
 4, false),

-- Seat Leon
(68, 5, 1, 2, 1, 1, 2,
 150, 1500, '1623UVW', 19000, 65000,
 '2020-03-17',
 'Compacto español equilibrado',
 5, false),

-- Skoda Octavia
(72, 6, 2, 5, 1, 1, 2,
 150, 2000, '2734VWX', 21000, 70000,
 '2019-07-25',
 'Berlina práctica y espaciosa',
 5, false),

-- Opel Astra
(77, 3, 1, 2, 1, 1, 2,
 130, 1500, '3845WXY', 16000, 85000,
 '2018-04-02',
 'Compacto económico',
 5, false),

-- Fiat 500
(80, 9, 1, 2, 1, 1, 2,
 70, 1200, '4956XYZ', 12000, 45000,
 '2021-01-05',
 'Coche urbano pequeño y eficiente',
 3, false),

-- Volvo XC60
(84, 6, 3, 3, 2, 4, 2,
 250, 2000, '5067AAA', 45000, 30000,
 '2022-07-18',
 'SUV premium sueco híbrido',
 5, false),

-- Porsche 911
(89, 7, 1, 1, 2, 2, 2,
 450, 3000, '6178BBB', 110000, 20000,
 '2021-03-15',
 'Deportivo de altas prestaciones',
 2, false),

-- Alfa Romeo Giulia
(92, 1, 1, 5, 2, 2, 2,
 280, 2000, '7289CCC', 42000, 45000,
 '2020-08-12',
 'Berlina italiana deportiva',
 4, false),

-- Cupra Formentor
(95, 10, 1, 3, 2, 2, 2,
 310, 2000, '8390DDD', 39000, 25000,
 '2023-05-10',
 'SUV deportivo español',
 5, false),

-- Jeep Wrangler
(100, 4, 2, 4, 1, 3, 2,
 200, 2200, '9401EEE', 50000, 40000,
 '2020-11-22',
 'Todoterreno preparado para aventura',
 5, false),

-- Dacia Sandero
(101, 6, 1, 2, 1, 1, 2,
 90, 1000, '0512FFF', 12000, 30000,
 '2022-02-01',
 'Coche económico y práctico',
 5, false);