alter table inventory.reservations
    add column if not exists status varchar(32) not null default 'RESERVED';

alter table inventory.reservations
    add column if not exists reason text;
