-- Usuarios de prueba
INSERT INTO usuarios (username, password, email, role) VALUES
('admin', '$2a$10$F/oyv4p3y0l8fKq8yVv4suP.y9Cmt.bA8rjVzZB7upT8a6Cflw7yS', 'admin@foro.com', 'ADMIN'),
('usuario', '$2a$10$F/oyv4p3y0l8fKq8yVv4suP.y9Cmt.bA8rjVzZB7upT8a6Cflw7yS', 'usuario@foro.com', 'USER');

-- Tópicos de prueba
INSERT INTO topicos (titulo, mensaje, autor, fecha_creacion) VALUES
('Bienvenidos al foro', 'Este es el primer mensaje de bienvenida', 'admin', CURRENT_TIMESTAMP),
('Pregunta sobre Spring Boot', '¿Cómo puedo configurar JWT en mi API?', 'usuario', CURRENT_TIMESTAMP);
