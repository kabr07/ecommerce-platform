create table if not exists orders (
                                      id bigserial primary key,
                                      order_id varchar(64) not null unique,
                                      product_id varchar(64) not null,
                                      qty int not null,
                                      status varchar(32) not null,
                                      created_at timestamptz not null default now()
);


