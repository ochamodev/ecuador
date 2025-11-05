create table persons
(
    id             uuid primary key,
    name           varchar(120)       not null,
    gender         varchar(20),
    birth_date     date               not null,
    identification varchar(50) unique not null,
    address        varchar(200),
    phone_number   varchar(30)
);

create table clients
(
    id            uuid primary key,
    client_id     varchar(60) unique not null,
    password_hash varchar(255) not null,
    status        varchar(20)  not null default 'ACTIVO',
    person_id     uuid         not null references persons (id)
);

create index if not exists idx_persons_identification on persons(identification);
create index if not exists idx_clients_client_id on clients(client_id);
create index if not exists idx_clients_person_id on clients(person_id);