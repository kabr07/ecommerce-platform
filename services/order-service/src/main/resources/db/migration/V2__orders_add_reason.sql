alter table orders.orders
    add column if not exists reason text;
