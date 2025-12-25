package com.ai.agent.common.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CommonUtilsTest {
    
    @Test
    public void testIsEmpty() {
        assertTrue(CommonUtils.isEmpty(""));
        assertTrue(CommonUtils.isEmpty(null));
        assertFalse(CommonUtils.isEmpty("test"));
        assertFalse(CommonUtils.isEmpty(" "));
    }
    
    @Test
    public void testIsNotEmpty() {
        assertFalse(CommonUtils.isNotEmpty(""));
        assertFalse(CommonUtils.isNotEmpty(null));
        assertTrue(CommonUtils.isNotEmpty("test"));
        assertTrue(CommonUtils.isNotEmpty(" "));
    }
    
    @Test
    public void testFormat() {
        String result = CommonUtils.format("Hello, {}!", "World");
        assertEquals("Hello, World!", result);
        
        String result2 = CommonUtils.format("{} + {} = {}", 1, 2, 3);
        assertEquals("1 + 2 = 3", result2);
    }
}