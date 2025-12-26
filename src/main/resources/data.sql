-- ============================
-- USUARIOS
-- ============================
INSERT INTO usuario (id, nombre, email, password, rol, fecha_registro) VALUES
(1, 'Admin Master', 'admin@montana.com', '$2a$12$tMYqa3DLa3g05wJP5iwnu.AXvbLwvCUk63euHahtEzn.fiWkC8ii.', 'ADMIN', CURRENT_DATE),
(2, 'Carlos Usuario', 'carlos@montana.com', '$2a$12$tMYqa3DLa3g05wJP5iwnu.AXvbLwvCUk63euHahtEzn.fiWkC8ii.', 'USUARIO', CURRENT_DATE),
(3, 'Ana Socia', 'ana@montana.com', '$2a$12$tMYqa3DLa3g05wJP5iwnu.AXvbLwvCUk63euHahtEzn.fiWkC8ii.', 'SOCIO', CURRENT_DATE),
(4, 'Luis Socio', 'luis@montana.com', '$2a$12$tMYqa3DLa3g05wJP5iwnu.AXvbLwvCUk63euHahtEzn.fiWkC8ii.', 'SOCIO', CURRENT_DATE);

-- ============================
-- SOCIOS
-- ============================
INSERT INTO socio (id, fecha_alta, cuota_pagada, usuario_id)
VALUES
(1, CURRENT_DATE, 50.00, 3),
(2, CURRENT_DATE, 50.00, 4);

-- ============================
-- HIJOS
-- ============================
INSERT INTO hijo (id, nombre, fecha_nacimiento, socio_id)
VALUES
(1, 'María', '2015-06-10', 1),
(2, 'Pablo', '2012-03-22', 1),
(3, 'Lucía', '2017-11-05', 2);

-- ============================
-- EVENTOS
-- ============================
INSERT INTO evento (id, titulo, descripcion, fecha, tipo, plazas_disponibles)
VALUES
(1, 'Excursión al Monte X', 'Ruta sencilla para todos los niveles', DATE_ADD(CURRENT_DATE, INTERVAL 10 DAY), 'EXCURSION', 20),
(2, 'Escalada en roca', 'Actividad para nivel intermedio', DATE_ADD(CURRENT_DATE, INTERVAL 20 DAY), 'ESCALADA', 10),
(3, 'Observación de aves', 'Salida tranquila para amantes de la fauna', DATE_ADD(CURRENT_DATE, INTERVAL 5 DAY), 'OBSERVACION_PAJAROS', 30),
(4, 'Senderismo nocturno', 'Ruta guiada bajo las estrellas', DATE_ADD(CURRENT_DATE, INTERVAL 15 DAY), 'SENDERISMO', 25);

-- ============================
-- INSCRIPCIONES
-- ============================
INSERT INTO inscripcion_evento (id, evento_id, socio_id, hijo_id, pagado)
VALUES (1, 1, 1, NULL, 1);

INSERT INTO inscripcion_evento (id, evento_id, socio_id, hijo_id, pagado)
VALUES (2, 3, NULL, 1, 1);

INSERT INTO inscripcion_evento (id, evento_id, socio_id, hijo_id, pagado)
VALUES (3, 2, 2, NULL, 1);

INSERT INTO inscripcion_evento (id, evento_id, socio_id, hijo_id, pagado)
VALUES (4, 4, NULL, 3, 1);
