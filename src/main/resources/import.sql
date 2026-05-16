INSERT INTO estudiante (
    estu_id,
    estu_nombre,
    estu_apellido,
    estu_fecha_nacimiento,
    estu_genero
)
VALUES (
    nextval('seq_estudiante'),
    'David',
    'Bailon',
    '2005-03-23',
    'M'
);