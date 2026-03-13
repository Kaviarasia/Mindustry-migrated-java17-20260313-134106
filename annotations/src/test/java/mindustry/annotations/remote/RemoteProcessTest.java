```java
package mindustry.annotations.remote;

import mindustry.annotations.Annotations.Remote;
import mindustry.annotations.Annotations.TypeIOHandler;
import mindustry.annotations.util.TypeIOResolver;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RemoteProcessTest {

    @Test
    public void testProcess() {
        // Test setup
        RemoteProcess process = new RemoteProcess();

        // Test process method
        try {
            process.process(null);
        } catch (Exception e) {
            fail("Exception occurred during process method call", e);
        }
    }

    @Test
    public void testSupportedAnnotationTypes() {
        // Test setup
        RemoteProcess process = new RemoteProcess();

        // Test supported annotation types
        String[] supportedTypes = process.getSupportedAnnotationTypes();
        assertNotNull(supportedTypes);
        assertEquals(2, supportedTypes.length);
        assertTrue(java.util.Arrays.asList(supportedTypes).contains("mindustry.annotations.Annotations.Remote"));
        assertTrue(java.util.Arrays.asList(supportedTypes).contains("mindustry.annotations.Annotations.TypeIOHandler"));
    }

    @Test
    public void testCallLocation() {
        // Test setup
        RemoteProcess process = new RemoteProcess();

        // Test call location
        String callLocation = process.callLocation;
        assertNotNull(callLocation);
        assertEquals("Call", callLocation);
    }
}
```