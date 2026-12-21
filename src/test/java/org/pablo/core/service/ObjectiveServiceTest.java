package org.pablo.core.service;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.pablo.core.exceptions.InvalidObjectiveException;
import org.pablo.core.model.Objective;
import org.pablo.core.repository.InMemoryObjectiveRepository;

class ObjectiveServiceTest {
    private InMemoryObjectiveRepository repository;
    private ObjectiveService service;

    @BeforeEach
    void setUp() {
        repository = new InMemoryObjectiveRepository();
        service = new ObjectiveService(repository);
    }

    private void assertRejected(String name, String description, BigDecimal goal) {
        assertThrows(InvalidObjectiveException.class,
                () -> service.createObjective(name, description, goal));
        assertTrue(repository.findAll().isEmpty());
    }

    @Test
    void createsObjectiveWithZeroBalance() {
        int id = service.createObjective("Car", "Used car", new BigDecimal("1000"));

        Objective saved = repository.findById(id).orElseThrow();
        assertEquals("Car", saved.name());
        assertEquals("Used car", saved.description());
        assertEquals(new BigDecimal("1000"), saved.goal());
        assertEquals(BigDecimal.ZERO, saved.balance());
    }

    @Test
    void rejectsNullValues() {
        assertRejected(null, "Used car", BigDecimal.TEN);
        assertRejected("Car", null, BigDecimal.TEN);
        assertRejected("Car", "Used car", null);
    }

    @Test
    void rejectsBlankName() {
        assertRejected("", "Used car", BigDecimal.TEN);
        assertRejected("   ", "Used car", BigDecimal.TEN);
    }

    @Test
    void rejectsZeroOrNegativeGoal() {
        assertRejected("Car", "Used car", BigDecimal.ZERO);
        assertRejected("Car", "Used car", new BigDecimal("-1"));
    }

    @Test
    void givesDifferentIds() {
        int first = service.createObjective("Car", "Used car", BigDecimal.TEN);
        int second = service.createObjective("Trip", "Beach", BigDecimal.TEN);

        assertNotEquals(first, second);
        assertEquals(2, repository.findAll().size());
    }
}