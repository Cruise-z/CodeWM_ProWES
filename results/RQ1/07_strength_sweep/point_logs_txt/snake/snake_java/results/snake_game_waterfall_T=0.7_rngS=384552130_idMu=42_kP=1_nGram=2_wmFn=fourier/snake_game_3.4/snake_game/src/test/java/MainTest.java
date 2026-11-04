/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Snake Game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main class can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainClassInstantiation() {
        // This test ensures that the Main class can be instantiated and run
        // without throwing exceptions during the basic setup process
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the basic functionality of the Score class.
     * This verifies one small core rule: scoring when food is consumed.
     */
    @Test
    public void testScoreUpdate() {
        // Create a new score instance
        Score score = new Score();
        
        // Verify initial score is zero
        assertEquals(0, score.getPoints(), "Initial score should be zero");
        
        // Update score (simulating food consumption)
        score.update();
        
        // Verify score increased by 10
        assertEquals(10, score.getPoints(), "Score should increase by 10 after food consumption");
        
        // Update score again
        score.update();
        
        // Verify score increased to 20
        assertEquals(20, score.getPoints(), "Score should increase to 20 after second food consumption");
    }
}