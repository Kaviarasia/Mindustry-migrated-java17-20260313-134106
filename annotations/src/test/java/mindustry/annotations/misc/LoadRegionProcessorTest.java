```java
package mindustry.annotations.misc;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoadRegionProcessorTest {

    @Test
    public void testCount() {
        LoadRegionProcessor processor = new LoadRegionProcessor();
        assertEquals(0, processor.count("test", "[]"));
        assertEquals(1, processor.count("test[]", "[]"));
        assertEquals(2, processor.count("test[][]", "[]"));
    }

    @Test
    public void testParse() {
        LoadRegionProcessor processor = new LoadRegionProcessor();
        assertEquals("\"test\"", processor.parse("test"));
        assertEquals("\"test\" + \" + ((mindustry.world.Block)content).size + \"", processor.parse("test@size"));
        assertEquals("\"test\" + \" + content.name + \"", processor.parse("test@"));
        assertEquals("\"test\" + \" + INDEX0 + \"", processor.parse("test#1"));
        assertEquals("\"test\" + \" + INDEX1 + \"", processor.parse("test#2"));
        assertEquals("\"test\" + \" + INDEX0 + \"", processor.parse("test#"));
    }
}
```