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
    /** Enum representing the direction of the snake. */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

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
        reset();
    }

    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        body.clear();
        // Initialize snake body at the center of the board
        int startX = 12 * UNIT_SIZE;
        int startY = 12 * UNIT_SIZE;
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Point(startX - i * UNIT_SIZE, startY));
        }
        direction = Direction.RIGHT;
        nextDirection = Direction.RIGHT;
    }

    /**
     * Moves the snake one unit in its current direction.
     */
    public void move() {
        // Update direction
        direction = nextDirection;
        
        // Get the head position
        Point head = body.get(0);
        Point newHead = new Point(head);
        
        // Calculate new head position based on direction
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
        body.add(new Point(tail));
    }

    /**
     * Sets the next direction for the snake.
     *
     * @param direction the new direction
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            nextDirection = direction;
        }
    }

    /**
     * Gets the current direction of the snake.
     *
     * @return the current direction
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * Gets the head of the snake.
     *
     * @return the head position
     */
    public Point getHead() {
        return body.get(0);
    }

    /**
     * Gets the body segments of the snake.
     *
     * @return list of body segments
     */
    public List<Point> getBody() {
        return new ArrayList<>(body);
    }

    /**
     * Draws the snake on the screen.
     *
     * @param g the Graphics object to use for drawing
     */
    public void draw(Graphics g) {
        g.setColor(Color.GREEN);
        for (Point segment : body) {
            g.fillRect(segment.x, segment.y, UNIT_SIZE, UNIT_SIZE);
        }
    }
}