package ru.netology.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.netology.exception.ErrorRepositoryException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class OrdersRepositoryImpl implements OrdersRepository {

    private static final String PATH_SCRIPT_FILE = "request.sql";
    private String script;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    @Autowired
    public OrdersRepositoryImpl(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    @Override
    public List<String> getProducts(String nameCustomer) {
        if (script == null) {
            script = read(PATH_SCRIPT_FILE);
        }
        if (script == null) {
            throw new ErrorRepositoryException("Ошибка чтения файла с запросом к базе данных");
        }
        Map<String, Object> params = Map.of("nameC", nameCustomer);
        return namedParameterJdbcTemplate.query(script, params, (rs, rowNum) -> rs.getString(1));
    }

    private static String read(String scriptFileName) {
        try (InputStream is = new ClassPathResource(scriptFileName).getInputStream();
             BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is))) {
            return bufferedReader.lines().collect(Collectors.joining("\n"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}