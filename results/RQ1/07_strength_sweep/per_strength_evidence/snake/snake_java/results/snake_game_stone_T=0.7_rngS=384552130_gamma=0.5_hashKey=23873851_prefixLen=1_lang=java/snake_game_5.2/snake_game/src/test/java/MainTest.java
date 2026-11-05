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
 * Protocol test for the Snake game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main method can be called without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainMethodRunsWithoutException() {
        // Simply calling main should not throw any exception
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    /**
     * Test the basic functionality of the Score class.
     * This verifies one small core rule.
     */
    @Test
    public void testScoreUpdateIncreasesScore() {
        Score score = new Score();
        int initialScore = score.getScore();
        score.update();
        int newScore = score.getScore();
        
        assertEquals(initialScore + 1, newScore, "Score should increase by 1 after update");
    }
}