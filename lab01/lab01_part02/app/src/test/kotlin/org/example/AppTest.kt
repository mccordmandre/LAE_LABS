package org.example

import kotlin.test.Test
import kotlin.test.assertNotNull

class AppTest { 
     @Test fun appHasAGreeting() {
         val classUnderTest = Greeter("World")
         assertNotNull(classUnderTest.greet(), "app should have a greeting")
     }
}