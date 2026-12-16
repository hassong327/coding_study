with milk as (
    select id, cart_id, name
    from cart_products
    where name = "Milk"
),
milk_and_yogurt as (
    select cart_products.*
    from cart_products join milk using (cart_id)
    where cart_products.name = "Yogurt"
)
select distinct cart_id
from milk_and_yogurt
order by cart_id