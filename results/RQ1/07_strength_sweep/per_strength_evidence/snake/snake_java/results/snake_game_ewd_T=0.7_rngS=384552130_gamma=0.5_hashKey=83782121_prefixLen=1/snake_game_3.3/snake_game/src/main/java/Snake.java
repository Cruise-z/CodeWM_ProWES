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
    private static final Color SNAKE_COLOR = Color.GREEN;
    
    private final List<Point> body;
    private Direction direction;
    private Direction nextDirection;
    
    /**
     * Constructs a new Snake instance with initial position and direction.
     */
    public Snake() {
        body = new ArrayList<>();
        direction = Direction.RIGHT;
        nextDirection = Direction.RIGHT;
        initializeBody();
    }
    
    /**
     * Initializes the snake's body at the starting position.
     */
    private void initializeBody() {
        // Initialize snake at the center of the board
        int startX = 12; // Starting X coordinate (middle of board)
        int startY = 12; // Starting Y coordinate (middle of board)
        
        body.clear();
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Point(startX - i, startY));
        }
    }
    
    /**
     * Moves the snake in the current direction.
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
                newHead.y -= 1;
                break;
            case DOWN:
                newHead.y += 1;
                break;
            case LEFT:
                newHead.x -= 1;
                break;
            case RIGHT:
                newHead.x += 1;
                break;
        }
        
        // Add new head position to the beginning of the body
        body.add(0, newHead);
        
        // Remove tail (last element) to simulate movement
        body.remove(body.size() - 1);
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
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
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction != Direction.UP && direction == Direction.DOWN) ||
            (this.direction != Direction.DOWN && direction == Direction.UP) ||
            (this.direction != Direction.LEFT && direction == Direction.RIGHT) ||
            (this.direction != Direction.RIGHT && direction == Direction.LEFT)) {
            this.nextDirection = direction;
        }
    }
    
    /**
     * Gets the head of the snake.
     *
     * @return the head position as a Point
     */
    public Point getHead() {
        return body.get(0);
    }
    
    /**
     * Gets the entire body of the snake.
     *
     * @return the list of points representing the snake body
     */
    public List<Point> getBody() {
        return new ArrayList<>(body);
    }
    
    /**
     * Draws the snake on the screen.
     *
     * @param g the Graphics object to draw on
     */
    public void draw(Graphics g) {
        g.setColor(SNAKE_COLOR);
        for (Point segment : body) {
            g.fillRect(segment.x * 25, segment.y * 25, 25, 25);
        }
    }
    
    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        initializeBody();
        direction = Direction.RIGHT;
        nextDirection = Direction.RIGHT;
    }
}