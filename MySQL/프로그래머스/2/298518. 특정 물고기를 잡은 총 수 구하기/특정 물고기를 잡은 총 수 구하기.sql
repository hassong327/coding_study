with bass_snapper as (
    select fish_type
    from fish_name_info
    where fish_name in ('BASS', 'SNAPPER')
)

select count(*)
from fish_info
where fish_type in (
    select fish_type
    from bass_snapper
)