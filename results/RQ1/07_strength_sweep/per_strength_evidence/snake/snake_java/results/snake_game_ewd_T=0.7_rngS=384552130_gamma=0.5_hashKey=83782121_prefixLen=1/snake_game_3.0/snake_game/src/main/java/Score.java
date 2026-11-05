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

import java.awt.*;

/**
 * Score represents the scoring system in the game.
 * It handles score updates and drawing.
 */
public class Score {
    private static final Color SCORE_COLOR = Color.WHITE;
    private static final Font SCORE_FONT = new Font("Arial", Font.BOLD, 20);
    
    private int value;
    
    /**
     * Constructor for the Score class.
     * Initializes the score to zero.
     */
    public Score() {
        this.value = 0;
    }
    
    /**
     * Updates the score when the snake eats food.
     */
    public void update() {
        value++;
    }
    
    /**
     * Gets the current score value.
     *
     * @return the current score
     */
    public int getValue() {
        return value;
    }
    
    /**
     * Resets the score to zero.
     */
    public void reset() {
        value = 0;
    }
    
    /**
     * Draws the score on the screen.
     *
     * @param g the Graphics object to use for drawing
     */
    public void draw(Graphics g) {
        g.setColor(SCORE_COLOR);
        g.setFont(SCORE_FONT);
        g.drawString("Score: " + value, 10, 30);
    }
}