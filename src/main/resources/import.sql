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

INSERT INTO profesor (
    prof_id,
    prof_nombre,
    prof_apellido,
    prof_email,
    prof_telefono,
    prof_salario
)
VALUES (
    nextval('seq_profesor'),
    'Juan',
    'Silva',
    'juan.silva@uce.edu.ec',
    '0991234567',
    1300.00
);