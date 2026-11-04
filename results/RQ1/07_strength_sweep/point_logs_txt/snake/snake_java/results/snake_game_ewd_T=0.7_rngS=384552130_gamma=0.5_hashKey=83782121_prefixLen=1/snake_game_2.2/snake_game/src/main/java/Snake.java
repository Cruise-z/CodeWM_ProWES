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
     * Constructor initializes the snake with default position and direction.
     */
    public Snake() {
        body = new ArrayList<>();
        direction = Direction.RIGHT;
        nextDirection = direction;
        reset();
    }

    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        body.clear();
        // Initialize snake at the center of the board
        int startX = 12 * UNIT_SIZE;
        int startY = 12 * UNIT_SIZE;
        
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Point(startX - i * UNIT_SIZE, startY));
        }
        
        direction = Direction.RIGHT;
        nextDirection = direction;
    }

    /**
     * Moves the snake one unit in its current direction.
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
                newHead.y -= UNIT_SIZE;
                break;
            case DOWN:
                newHead.y += UNIT_SIZE;
                break;
            case LEFT:
                newHead.x -= UNIT_SIZE;
                break;
            case RIGHT:
                newHead.x += UNIT_SIZE;
                break;
        }
        
        // Add new head position
        body.add(0, newHead);
        
        // Remove tail
        body.remove(body.size() - 1);
    }

    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Get the tail position
        Point tail = body.get(body.size() - 1);
        
        // Add new segment at tail position
        body.add(new Point(tail.x, tail.y));
    }

    /**
     * Changes the snake's direction if the new direction is not opposite to current.
     *
     * @param keyCode The key code representing the desired direction
     */
    public void changeDirection(int keyCode) {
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
        
        // Draw snake head (different color)
        g.setColor(Color.LIGHT_GRAY);
        Point head = body.get(0);
        g.fillRect(head.x, head.y, UNIT_SIZE, UNIT_SIZE);
    }

    /**
     * Gets the head position of the snake.
     *
     * @return The head position as a Point
     */
    public Point getHead() {
        return body.get(0);
    }

    /**
     * Gets the entire body of the snake.
     *
     * @return A list of points representing the snake body
     */
    public List<Point> getBody() {
        return new ArrayList<>(body);
    }
    
    /**
     * Enum representing possible directions for the snake.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}