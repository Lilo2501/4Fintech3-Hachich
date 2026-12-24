package tn.esprit.backend;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class MainTest {
    @Test
    void instanceCreated() {
        assertNotNull(new BackendApplication());
    }
}
