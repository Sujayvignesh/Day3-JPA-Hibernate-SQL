package Day3_JPA_Hibernate_SQL;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository repository;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
        repository.save(new Employee("Sujay", 30000));
        repository.save(new Employee("Arun", 45000));
        repository.save(new Employee("Rahul", 25000));
    }

    @Test
    void testFindAllEmployees() {
        assertEquals(3, repository.findAll().size());
    }

    @Test
    void testSearchByName() {
        List<Employee> result = repository.searchByName("Sujay");
        assertEquals(1, result.size());
    }

    @Test
    void testSalaryGreaterThan() {
        List<Employee> result =
                repository.findEmployeesWithSalaryGreaterThan(30000);

        assertEquals(1, result.size());
        assertEquals("Arun", result.get(0).getName());
    }
}