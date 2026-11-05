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
import java.util.ArrayList;
import java.util.List;

/**
 * Snake represents the snake entity in the game.
 * It handles snake movement, growth, and drawing.
 */
public class Snake {
    private static final int INITIAL_LENGTH = 3;
    private static final int UNIT_SIZE = 25;
    
    private final List<Point> body;
    private Direction direction;
    private Direction nextDirection;
    
    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        body = new ArrayList<>();
        direction = Direction.RIGHT;
        nextDirection = Direction.RIGHT;
        reset();
    }
    
    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        body.clear();
        direction = Direction.RIGHT;
        nextDirection = Direction.RIGHT;
        
        // Initialize snake at the center of the board
        int startX = 12 * UNIT_SIZE;
        int startY = 12 * UNIT_SIZE;
        
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Point(startX - i * UNIT_SIZE, startY));
        }
    }
    
    /**
     * Moves the snake one unit in the current direction.
     */
    public void move() {
        // Update direction
        direction = nextDirection;
        
        // Get the head position
        Point head = body.get(0);
        
        // Calculate new head position based on direction
        Point newHead = new Point(head.x, head.y);
        switch (direction) {
            case UP:
                newHead.translate(0, -UNIT_SIZE);
                break;
            case DOWN:
                newHead.translate(0, UNIT_SIZE);
                break;
            case LEFT:
                newHead.translate(-UNIT_SIZE, 0);
                break;
            case RIGHT:
                newHead.translate(UNIT_SIZE, 0);
                break;
        }
        
        // Add new head to the beginning of the body
        body.add(0, newHead);
        
        // Remove tail
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Get the tail position
        Point tail = body.get(body.size() - 1);
        
        // Add new segment at the tail
        body.add(new Point(tail.x, tail.y));
    }
    
    /**
     * Sets the next direction for the snake.
     * Prevents 180-degree turns.
     *
     * @param keyCode The key code representing the desired direction
     */
    public void setDirection(int keyCode) {
        switch (keyCode) {
            case KeyEvent.VK_UP:
                if (direction != Direction.DOWN) {
                    nextDirection = Direction.UP;
                }
                break;
            case KeyEvent.VK_DOWN:
                if (direction != Direction.UP) {
                    nextDirection = Direction.DOWN;
                }
                break;
            case KeyEvent.VK_LEFT:
                if (direction != Direction.RIGHT) {
                    nextDirection = Direction.LEFT;
                }
                break;
            case KeyEvent.VK_RIGHT:
                if (direction != Direction.LEFT) {
                    nextDirection = Direction.RIGHT;
                }
                break;
        }
    }
    
    /**
     * Gets the head of the snake.
     *
     * @return The head position as a Point
     */
    public Point getHead() {
        return body.get(0);
    }
    
    /**
     * Gets the entire body of the snake.
     *
     * @return A list of Points representing the snake's body
     */
    public List<Point> getBody() {
        return body;
    }
    
    /**
     * Draws the snake on the screen.
     *
     * @param g The graphics context to draw on
     */
    public void draw(Graphics g) {
        // Draw snake body
        g.setColor(Color.GREEN);
        for (Point segment : body) {
            g.fillRect(segment.x, segment.y, UNIT_SIZE, UNIT_SIZE);
        }
        
        // Draw snake head differently
        g.setColor(Color.LIGHT_GRAY);
        Point head = body.get(0);
        g.fillRect(head.x, head.y, UNIT_SIZE, UNIT_SIZE);
    }
    
    /**
     * Enum representing the possible directions of the snake.
     */
    enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}