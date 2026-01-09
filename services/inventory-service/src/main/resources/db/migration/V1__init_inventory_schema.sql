create schema if not exists inventory;

create table if not exists inventory.stock (
                                               product_id varchar(64) primary key,
                                               available int not null check (available >= 0)
);

create table if not exists inventory.reservations (
                                                      id bigserial primary key,
                                                      order_id varchar(64) not null unique,
                                                      product_id varchar(64) not null,
                                                      qty int not null check (qty > 0),
                                                      created_at timestamptz not null default now()
);

-- seed для тестов
insert into inventory.stock(product_id, available)
values ('p1', 2)
    on conflict (product_id) do nothing;
