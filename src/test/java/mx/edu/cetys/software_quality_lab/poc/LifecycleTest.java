package mx.edu.cetys.software_quality_lab.poc;

import org.junit.jupiter.api.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@DisplayName("Lifecicle Test")
public class LifecycleTest {
    private static final Logger LOG = LoggerFactory.getLogger(LifecycleTest.class);

    @BeforeAll
    static void beforeAll(){
        LOG.info("Before All");
    }

    @AfterAll
    static void afterAll(){
        LOG.info("After All");
    }

    @BeforeEach
    void beforeEach(){
        LOG.info("Before Each");
    }

    @AfterEach
    void afterEach(){
        LOG.info("After Each");
    }

    @Test
    @DisplayName("Test 1")
    void test1(){
        LOG.info("Test 1");
    }

    @Test
    @DisplayName("Test 2")
    void test2(){
        LOG.info("Test 2");
    }

    @Test
    @DisplayName("Test 3")
    void test3(){
        LOG.info("Test 3");
    }
}
