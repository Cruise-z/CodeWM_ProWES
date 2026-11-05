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

/**
 * Score represents the scoring system in the game.
 * It handles score updates and provides access to the current score value.
 */
public class Score {
    private int value;
    
    /**
     * Constructs a new Score instance with initial value of 0.
     */
    public Score() {
        this.value = 0;
    }
    
    /**
     * Updates the score by incrementing it by 1.
     */
    public void update() {
        this.value++;
    }
    
    /**
     * Gets the current score value.
     *
     * @return the current score
     */
    public int getValue() {
        return this.value;
    }
    
    /**
     * Resets the score to zero.
     */
    public void reset() {
        this.value = 0;
    }
}