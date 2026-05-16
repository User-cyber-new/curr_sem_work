package org.example.mebkuch.infrastructure.persistence.repositories.eav;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mebkuch.domain.models.filter.AttributeFilter;
import org.example.mebkuch.domain.repository.eav.IProductAttributeFilterRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.stream.Collectors;
// добить реализацию

@Slf4j
@Repository
@Primary
@RequiredArgsConstructor
public class ProductAttributeFilterRepositoryImpl implements IProductAttributeFilterRepository {

    private final EntityManager entityManager;

    @Override
    public Set<Long> findProductIdsByAttributes(List<AttributeFilter> filters) {

        if (filters == null || filters.isEmpty()) {
            return Set.of();
        }

        StringBuilder sql = new StringBuilder("""
            SELECT pfi.product_id
            FROM product_filter_index pfi
            JOIN attribute_value av ON av.id = pfi.attribute_value_id
            WHERE
        """);

        List<String> orGroups = new ArrayList<>();
        Map<String, Object> params = new HashMap<>();

        int i = 0;

        for (AttributeFilter filter : filters) {

            List<String> inner = new ArrayList<>();

            String attrParam = "attrId" + i;
            log.info("aтрибутный id:  " + filter.getAttributeId());
            params.put(attrParam, filter.getAttributeId());
            log.info("значение из мапы: " + params.get(attrParam) + " сам ключ: " + attrParam);


            // TEXT
            if (filter.getValueText() != null) {
                String valParam = "text" + i;
                params.put(valParam, filter.getValueText());

                inner.add("(pfi.attribute_id = :" + attrParam +
                        " AND av.value_text = :" + valParam + ")");
            }

            // NUMBER
            if (filter.getValueNumber() != null) {
                String valParam = "num" + i;
                params.put(valParam, filter.getValueNumber());

                inner.add("(pfi.attribute_id = :" + attrParam +
                        " AND av.value_number = :" + valParam + ")");
            }

            // BOOLEAN
            if (filter.getValueBoolean() != null) {
                String valParam = "bool" + i;
                params.put(valParam, filter.getValueBoolean());

                inner.add("(pfi.attribute_id = :" + attrParam +
                        " AND av.value_boolean = :" + valParam + ")");
            }

            // RANGE
            if (filter.getMinValue() != null || filter.getMaxValue() != null) {

                List<String> range = new ArrayList<>();
                range.add("pfi.attribute_id = :" + attrParam);

                if (filter.getMinValue() != null) {
                    String minParam = "min" + i;
                    params.put(minParam, filter.getMinValue());
                    range.add("av.value_number >= :" + minParam);
                }

                if (filter.getMaxValue() != null) {
                    String maxParam = "max" + i;
                    params.put(maxParam, filter.getMaxValue());
                    range.add("av.value_number <= :" + maxParam);
                }

                inner.add("(" + String.join(" AND ", range) + ")");
            }

            if (!inner.isEmpty()) {
                orGroups.add("(" + String.join(" OR ", inner) + ")");
            }

            i++;
        }

        sql.append(String.join(" AND ", orGroups));

//        sql.append("""
//            GROUP BY pfi.product_id
//            HAVING COUNT(DISTINCT pfi.attribute_id) = :filterCount
//        """);
//
//        params.put("filterCount", filters.size());

        Query query = entityManager.createNativeQuery(sql.toString());

        // роверка самой строки запроса:
        log.info(sql.toString());

        log.info("мапа с параметрами: " + params.toString());

        params.forEach(query::setParameter);

        List<Long> result = query.getResultList();

        log.info(result.toString());

        return result.stream().collect(Collectors.toSet());
    }
}