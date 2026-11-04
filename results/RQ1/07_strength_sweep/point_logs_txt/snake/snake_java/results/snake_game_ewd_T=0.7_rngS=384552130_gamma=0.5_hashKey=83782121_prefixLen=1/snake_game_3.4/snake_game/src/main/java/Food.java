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
    
    private Point position;
    private final Random random;
    private final int unitSize;
    private final int boardWidth;
    private final int boardHeight;
    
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
    }
    
    /**
     * Generates a new food position at a random location on the board.
     *
     * @param unitSize the size of each unit on the game board
     * @param boardWidth the width of the game board
     * @param boardHeight the height of the game board
     */
    public void generate(int unitSize, int boardWidth, int boardHeight) {
        int maxX = boardWidth / unitSize - 1;
        int maxY = boardHeight / unitSize - 1;
        
        int x = random.nextInt(maxX + 1);
        int y = random.nextInt(maxY + 1);
        
        position = new Point(x, y);
    }
    
    /**
     * Checks if the snake has eaten the food.
     *
     * @param head the head position of the snake
     * @return true if the snake head is at the food position, false otherwise
     */
    public boolean isEaten(Point head) {
        return head.equals(position);
    }
    
    /**
     * Draws the food on the game board.
     *
     * @param g the Graphics object to draw on
     */
    public void draw(Graphics g) {
        g.setColor(FOOD_COLOR);
        g.fillOval(position.x * unitSize, position.y * unitSize, unitSize, unitSize);
    }
}