with parent_ids as (
    select parent_id, count(*) as child_count
    from ecoli_data
    group by parent_id
    having parent_id is not null
)
select id,
    case
        when child_count is not null then child_count
        else 0
    end as child_count
from ecoli_data left join parent_ids on (ecoli_data.id = parent_ids.parent_id)
