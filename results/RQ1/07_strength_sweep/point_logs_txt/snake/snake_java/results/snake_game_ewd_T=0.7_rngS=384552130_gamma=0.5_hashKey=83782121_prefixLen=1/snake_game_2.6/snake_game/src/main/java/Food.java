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
import java.util.List;
import java.util.Random;

/**
 * Food represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    private static final int UNIT_SIZE = 25;
    private Point position;
    private final Random random;

    /**
     * Constructor initializes the food with a random generator.
     *
     * @param random The random number generator to use for food placement
     */
    public Food(Random random) {
        this.random = random;
        this.position = new Point(0, 0);
    }

    /**
     * Generates a new food position that doesn't overlap with the snake's body.
     *
     * @param snakeBody The current body positions of the snake
     * @param map       The game map for boundary checking
     */
    public void generate(List<Point> snakeBody, Map map) {
        boolean validPosition;
        do {
            // Generate random position within map boundaries
            int x = random.nextInt(map.getWidth() / UNIT_SIZE) * UNIT_SIZE;
            int y = random.nextInt(map.getHeight() / UNIT_SIZE) * UNIT_SIZE;
            
            position = new Point(x, y);
            
            // Check if position overlaps with snake body
            validPosition = true;
            for (Point segment : snakeBody) {
                if (segment.equals(position)) {
                    validPosition = false;
                    break;
                }
            }
        } while (!validPosition);
    }

    /**
     * Checks if the snake has eaten the food.
     *
     * @param head The head position of the snake
     * @return true if the snake head is at the food position, false otherwise
     */
    public boolean isEaten(Point head) {
        return head.equals(position);
    }

    /**
     * Draws the food on the screen.
     *
     * @param g The graphics context to draw on
     */
    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(position.x, position.y, UNIT_SIZE, UNIT_SIZE);
    }
}