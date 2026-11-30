package com.example;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class AppInfoTest {

    @Test
    public void returnsWelcomeMessage() {
        AppInfo app = new AppInfo();
        assertEquals(
            "Hello from the Jenkins private repository demo!",
            app.getMessage()
        );
    }

    @Test
    public void returnsApplicationName() {
        AppInfo app = new AppInfo();
        assertEquals("Jenkins Private Demo", app.getApplicationName());
    }
}
