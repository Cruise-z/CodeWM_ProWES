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
 * Score class implements the scoring rules for the Snake game.
 * It tracks and updates the player's score based on snake length.
 */
public class Score {
    private int value;

    /**
     * Constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.value = 0;
    }

    /**
     * Updates the score based on the current length of the snake.
     * Each unit of snake length increases the score by 10 points.
     * 
     * @param snakeLength The current length of the snake
     */
    public void update(int snakeLength) {
        this.value = snakeLength * 10;
    }

    /**
     * Gets the current score value.
     * 
     * @return The current score
     */
    public int getValue() {
        return this.value;
    }
}