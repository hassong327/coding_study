with selled_in_may as (
    select distinct product_id, sum(amount) as cnt
    from food_order
    where month(produce_date)=5
    group by product_id
)

select FOOD_PRODUCT.product_id, FOOD_PRODUCT.product_name, selled_in_may.cnt*food_product.price as total_sales
from food_product join selled_in_may using(product_id)
order by total_sales desc, product_id asc;