select product_name
from netology_1.orders
         join netology_1.customers ON orders.customer_id = customers.id
where name ~* :nameC;