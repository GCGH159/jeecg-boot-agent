package org.jeecg.common.util;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.deepseek.pojo.BaseQuery;
import org.jeecg.modules.deepseek.pojo.SQLType;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class QueryWrapperUtil {

    /**
     * 根据 SQL 动态构建 QueryWrapper 和分页信息
     *
     * @param sql 查询语句，例如：SELECT * FROM web_teammx WHERE AREAADVISER LIKE '%美国%' AND WORKTIME > 8 LIMIT 0, 10
     * @param clazz 实体类类型
     * @param <T> 泛型实体类型
     * @return 动态构建的 QueryWrapper 和分页信息
     */
    public static <T> QueryWrapperWithPage<T> build(String sql, Class<T> clazz) {
        QueryWrapper<T> queryWrapper = new QueryWrapper<>();
        Page<T> page = null;

        // 解析 WHERE 子句
        String whereRegex = "(?i)WHERE (.+?)(?= LIMIT|$)";
        Matcher whereMatcher = Pattern.compile(whereRegex).matcher(sql);

        if (whereMatcher.find()) {
            String whereClause = whereMatcher.group(1).trim();

            // 分割条件（假设条件之间用 AND 连接）
            String[] conditions = whereClause.split("(?i) AND ");

            for (String condition : conditions) {
                parseCondition(condition.trim(), queryWrapper);
            }
        }

        // 解析 LIMIT 子句
        String limitRegex = "(?i)LIMIT (\\d+),\\s*(\\d+)";
        Matcher limitMatcher = Pattern.compile(limitRegex).matcher(sql);

        if (limitMatcher.find()) {
            long current = Long.parseLong(limitMatcher.group(1)) / Long.parseLong(limitMatcher.group(2)) + 1;
            long size = Long.parseLong(limitMatcher.group(2));
            page = new Page<>(current, size);
        }

        return new QueryWrapperWithPage<>(queryWrapper, page);
    }
    private static void parseGroupByClause(String sql, QueryWrapper<?> queryWrapper) {
        String groupByRegex = "(?i)GROUP BY (.+?)(?= ORDER BY| LIMIT|$)";
        Matcher groupByMatcher = Pattern.compile(groupByRegex).matcher(sql);

        if (groupByMatcher.find()) {
            String groupByClause = groupByMatcher.group(1).trim();
            String[] groupByFields = groupByClause.split(",");
            queryWrapper.groupBy(Arrays.asList(groupByFields));
        }
    }

    private static void parseOrderByClause(String sql, QueryWrapper<?> queryWrapper) {
        String orderByRegex = "(?i)ORDER BY (.+?)(?= LIMIT|$)";
        Matcher orderByMatcher = Pattern.compile(orderByRegex).matcher(sql);

        if (orderByMatcher.find()) {
            String orderByClause = orderByMatcher.group(1).trim();
            String[] orderByFields = orderByClause.split(",");

            for (String field : orderByFields) {
                field = field.trim();
                if (field.endsWith(" DESC")) {
                    queryWrapper.orderByDesc(field.replace(" DESC", "").trim());
                } else if (field.endsWith(" ASC")) {
                    queryWrapper.orderByAsc(field.replace(" ASC", "").trim());
                } else {
                    queryWrapper.orderByAsc(field); // 默认升序
                }
            }
        }
    }
    /**
     * 解析单个条件并添加到 QueryWrapper
     *
     * @param condition 条件字符串，例如：AREAADVISER LIKE '%美国%' 或 WORKTIME > 8
     * @param queryWrapper QueryWrapper 实例
     */
    private static void parseCondition(String condition, QueryWrapper<?> queryWrapper) {
        if (condition.contains(" LIKE ")) {
            String[] parts = condition.split(" LIKE ");
            queryWrapper.like(trim(parts[0]), trim(parts[1]).replace("'", "").replace("%", ""));
        } else if (condition.contains(" > ")) {
            String[] parts = condition.split(" > ");
            queryWrapper.gt(trim(parts[0]), parseValue(parts[1]));
        } else if (condition.contains(" < ")) {
            String[] parts = condition.split(" < ");
            queryWrapper.lt(trim(parts[0]), parseValue(parts[1]));
        } else if (condition.contains(" = ")) {
            String[] parts = condition.split(" = ");
            queryWrapper.eq(trim(parts[0]), parseValue(parts[1]));
        } else if (condition.contains(" IN ")) {
            String[] parts = condition.split(" IN ");
            String[] values = parts[1].replaceAll("[()]", "").split(",");
            queryWrapper.in(trim(parts[0]), (Object[]) values);
        }
        // 扩展其他操作符
    }
    /**
     * 去除多余空格或引号
     *
     * @param str 输入字符串
     * @return 处理后的字符串
     */
    private static String trim(String str) {
        return str.trim().replace("'", "");
    }

    /**
     * 将字符串解析为对应的数据类型
     *
     * @param value 字符串值
     * @return 转换后的值
     */
    private static Object parseValue(String value) {
        value = value.trim().replace("'", "");
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return value;
        }
    }
    /**
     * 内部类，封装 QueryWrapper 和分页信息
     */
    public static class QueryWrapperWithPage<T> {
        private final QueryWrapper<T> queryWrapper;
        private final Page<T> page;

        public QueryWrapperWithPage(QueryWrapper<T> queryWrapper, Page<T> page) {
            this.queryWrapper = queryWrapper;
            this.page = page;
        }

        public QueryWrapper<T> getQueryWrapper() {
            return queryWrapper;
        }

        public Page<T> getPage() {
            return page;
        }
    }



    /**
     * 根据传入的查询实体类生成 QueryWrapper
     *
     * @param query 查询实体类
     * @param <T>   查询实体类类型
     * @return QueryWrapper
     */
    public static <T extends BaseQuery, M> QueryWrapper<M> buildQueryWrapper(T query, Class<M> clazz) {
        QueryWrapper<M> queryWrapper = new QueryWrapper<>();


        Map<String, SQLType> queryFields = query.getQueryFields();
        System.out.println("queryFields = " + queryFields);
        if (queryFields != null) {
            for (Map.Entry<String, SQLType> entry : queryFields.entrySet()) {
                String fieldName = entry.getKey();

                SQLType queryType = entry.getValue();
                try {
                    Field field  = query.getClass().getDeclaredField(fieldName);
                    field.setAccessible(true);
                    Object value = field.get(query);
                    if (Objects.nonNull(value)) {
                        switch (queryType) {
                            case EQ:
                                queryWrapper.eq(fieldName, value);
                                break;
                            case LIKE:
                                queryWrapper.like(fieldName, value);
                                break;
                            case GT:
                                System.out.println("value = " + value);
                                queryWrapper.gt(fieldName, value);
                                break;
                            case LT:
                                System.out.println("value = " + value);
                                queryWrapper.lt(fieldName, value);
                                break;
                            case NO_LIKE:
                                queryWrapper.notLike(fieldName, value);

                                break;

                        }
                    }
                } catch (NoSuchFieldException | IllegalAccessException e) {
                    throw new RuntimeException("Error processing field: " + fieldName, e);
                }
            }
        }
        System.out.println("queryWrapper.getSqlSelect() = " + queryWrapper.getSqlSelect());
        return queryWrapper;
    }


    private static SQLType determineQueryType(Field field) {
        // 示例：通过字段名称判断类型（可以扩展为注解判断或其他规则）
        if (field.getName().toLowerCase().contains("name") || field.getName().toLowerCase().contains("region")) {
            return SQLType.LIKE;
        } else {
            return SQLType.EQ;
        }
    }
}
