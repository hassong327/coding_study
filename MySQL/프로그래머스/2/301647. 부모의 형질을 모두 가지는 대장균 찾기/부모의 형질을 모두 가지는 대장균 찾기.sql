with id_geno as (
    select id, genotype
    from ecoli_data
)

select e.id, e.genotype, (select genotype from id_geno where e.parent_id = id)
from ecoli_data as e
where (e.genotype & (select genotype from id_geno where e.parent_id = id)) = (select genotype from id_geno where e.parent_id = id)
order by id;