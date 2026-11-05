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
    private static final Color FOOD_COLOR = Color.RED;
    private static final int FOOD_SIZE = 25;
    
    private Point position;
    private final Random random;
    private final int unitSize;
    private final int boardWidth;
    private final int boardHeight;
    private boolean eaten;
    
    /**
     * Constructs a new Food instance.
     *
     * @param random the random number generator
     * @param unitSize the size of each unit on the game board
     * @param boardWidth the width of the game board
     * @param boardHeight the height of the game board
     */
    public Food(Random random, int unitSize, int boardWidth, int boardHeight) {
        this.random = random;
        this.unitSize = unitSize;
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;
        this.position = new Point(0, 0);
        this.eaten = true;
    }
    
    /**
     * Generates a new position for the food on the game board.
     *
     * @param unitSize the size of each unit on the game board
     * @param boardWidth the width of the game board
     * @param boardHeight the height of the game board
     */
    public void generate(int unitSize, int boardWidth, int boardHeight) {
        // Generate a random position within the board boundaries
        int x = random.nextInt(boardWidth / unitSize) * unitSize;
        int y = random.nextInt(boardHeight / unitSize) * unitSize;
        
        this.position = new Point(x, y);
        this.eaten = false;
    }
    
    /**
     * Checks if the snake has eaten the food.
     *
     * @param head the head position of the snake
     * @return true if the snake's head is at the same position as the food, false otherwise
     */
    public boolean isEaten(Point head) {
        return !eaten && head.equals(position);
    }
    
    /**
     * Marks the food as consumed.
     */
    public void consume() {
        eaten = true;
    }
    
    /**
     * Draws the food on the game panel.
     *
     * @param g the Graphics object to draw on
     */
    public void draw(Graphics g) {
        if (!eaten) {
            g.setColor(FOOD_COLOR);
            g.fillOval(position.x, position.y, FOOD_SIZE, FOOD_SIZE);
        }
    }
}