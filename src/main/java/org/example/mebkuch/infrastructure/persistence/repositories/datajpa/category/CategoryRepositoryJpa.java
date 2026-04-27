package org.example.mebkuch.infrastructure.persistence.repositories.datajpa.category;

import org.example.mebkuch.infrastructure.persistence.entities.category.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepositoryJpa extends JpaRepository<CategoryEntity, Long> {
    Optional<CategoryEntity> findByName(String name);

//    @Query(value = """
//        with recursive r as(
//            select
//                e.id as child_id,
//                e.parent_id,
//                0 as depth_
//            from category e
//            where e.id = :childId
//
//            union all
//
//            select
//                e.id,
//                e.parent_id,
//                r.depth_ + 1 as depth_
//            from category e
//                join r on e.id = r.parent_id
//        )
//        select depth_ from r
//        where r.child_id = :parentId
//        """,
//            nativeQuery = true)
//    Integer findDepth(@Param("parentId") Long parentId,
//                      @Param("childId") Long childId);

    @Query(value = """
        with cte_children as (
            select ancestor_id
            from category_tree
            where descendant_id = :descendantId and "depth" > 0 and "depth" <= :depth)
        select c.id, c.name, parent_id
        from category c
        where exists (select * from cte_children where ancestor_id = c.id);
    """, nativeQuery = true)
    List<CategoryEntity> findByDescendantAndDepth(
            @Param("descendantId") Long descendantId,
            @Param("depth") Integer depth
    );

    @Modifying
    @Query("DELETE FROM CategoryEntity c WHERE c.id = :id")
    int deleteByIdReturnCount(@Param("id") Long id);

}
