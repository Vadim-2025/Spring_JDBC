insert into netology_2.CUSTOMERS (name, surname, age, phone_number)
values ('VADIM', 'ALEKSEEV', 38, '+77553235148'),
       ('ANDREY', 'LAKHNOV', 38, '+77855458844'),
       ('ALBINA', 'TEREGULOVA', 45, '+79486981234'),
       ('ALEKSANDR', 'RESHETILO', 34, '+75388746531'),
       ('ALEXEY', 'DAVYDOV', 28, '+77895549669');

insert into netology_2.ORDERS (customer_id, product_name, amount)
values (1, 'Молоко', 150),
       (2, 'Хлеб', 150),
       (3, 'Сыр', 150),
       (4, 'Яблоко', 250),
       (5, 'Масло', 150);