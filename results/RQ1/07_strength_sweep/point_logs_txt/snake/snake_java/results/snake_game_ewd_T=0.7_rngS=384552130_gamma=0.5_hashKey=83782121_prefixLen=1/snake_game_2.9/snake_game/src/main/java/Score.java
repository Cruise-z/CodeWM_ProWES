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
 * Score manages the scoring rules for the snake game.
 * It tracks the player's score and updates it when food is consumed.
 */
public class Score {
    private int points;

    /**
     * Constructor initializes the score to zero.
     */
    public Score() {
        points = 0;
    }

    /**
     * Updates the score when the snake consumes food.
     */
    public void update() {
        points++;
    }

    /**
     * Gets the current score.
     *
     * @return the current points
     */
    public int getPoints() {
        return points;
    }
}