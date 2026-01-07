create table if not exists users (
                                     id bigserial primary key,
                                     email varchar(255) not null unique,
                                     password_hash varchar(255) not null,
                                     enabled boolean not null default true,
                                     created_at timestamptz not null default now()
);

create table if not exists roles (
                                     id bigserial primary key,
                                     name varchar(50) not null unique
);

create table if not exists user_roles (
                                          user_id bigint not null references users(id) on delete cascade,
                                          role_id bigint not null references roles(id) on delete cascade,
                                          primary key (user_id, role_id)
);

create table if not exists refresh_tokens (
                                              id bigserial primary key,
                                              user_id bigint not null references users(id) on delete cascade,
                                              token varchar(512) not null unique,
                                              expires_at timestamptz not null,
                                              revoked boolean not null default false,
                                              created_at timestamptz not null default now()
);

insert into roles(name) values ('ROLE_USER') on conflict do nothing;
insert into roles(name) values ('ROLE_MANAGER') on conflict do nothing;
insert into roles(name) values ('ROLE_ADMIN') on conflict do nothing;
