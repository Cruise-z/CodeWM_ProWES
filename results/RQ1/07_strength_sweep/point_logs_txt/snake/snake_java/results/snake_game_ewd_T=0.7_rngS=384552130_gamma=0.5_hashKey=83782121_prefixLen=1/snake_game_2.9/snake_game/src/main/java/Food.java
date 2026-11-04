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
     * Constructor initializes the food with a random position.
     */
    public Food() {
        random = new Random();
        position = new Point();
        generate(null, null); // Initialize with a random position
    }

    /**
     * Generates a new food position that doesn't overlap with the snake.
     *
     * @param snake the snake object to avoid overlapping with
     * @param map the map object to ensure food stays within bounds
     */
    public void generate(Snake snake, Map map) {
        boolean validPosition = false;
        int x, y;
        
        while (!validPosition) {
            // Generate random position within board boundaries
            x = random.nextInt(24) * UNIT_SIZE;
            y = random.nextInt(24) * UNIT_SIZE;
            
            // Check if position is valid (not on snake body)
            if (snake != null) {
                boolean onSnake = false;
                for (Point segment : snake.getBody()) {
                    if (segment.x == x && segment.y == y) {
                        onSnake = true;
                        break;
                    }
                }
                
                if (!onSnake) {
                    validPosition = true;
                }
            } else {
                // If no snake provided, just ensure it's within bounds
                validPosition = true;
            }
        }
        
        position.setLocation(x, y);
    }

    /**
     * Checks if the snake has consumed the food.
     *
     * @param snake the snake object to check against
     * @return true if the snake head is at the food position, false otherwise
     */
    public boolean consume(Snake snake) {
        if (snake == null) {
            return false;
        }
        
        Point head = snake.getHead();
        return head.x == position.x && head.y == position.y;
    }

    /**
     * Draws the food on the screen.
     *
     * @param g the Graphics object to use for drawing
     */
    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval(position.x, position.y, UNIT_SIZE, UNIT_SIZE);
    }
}