insert into persons (id, name, gender, birth_date, identification, address, phone_number)
values
    ('00000000-0000-0000-0000-000000000001','Jose Lema','MASCULINO','1980-01-15','CC-123','Otavalo sn y principal','098254785'),
    ('00000000-0000-0000-0000-000000000002','Marianela Montalvo','FEMENINO','1988-05-10','CC-222','Amazonas y NNUU','098458785'),
    ('00000000-0000-0000-0000-000000000003','Juan Osorio','MASCULINO','1985-04-20','CC-333','12 de Octubre y Colón','099856784')
on conflict (id) do nothing;

-- Clientes
insert into clients (id, client_id, password_hash, status, person_id)
values
    ('11111111-1111-1111-1111-111111111111','jlema','202cb962ac59075b964b07152d234b70','ACTIVO','00000000-0000-0000-0000-000000000001'),
    ('22222222-2222-2222-2222-222222222222','mmontalvo','202cb962ac59075b964b07152d234b70','ACTIVO','00000000-0000-0000-0000-000000000002'),
    ('33333333-3333-3333-3333-333333333333','josorio','202cb962ac59075b964b07152d234b70','INACTIVO','00000000-0000-0000-0000-000000000003')
on conflict (id) do nothing;
