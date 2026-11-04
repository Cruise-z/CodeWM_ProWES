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
        nextDirection = direction;
        initializeBody();
    }
    
    /**
     * Initializes the snake's body at the starting position.
     */
    private void initializeBody() {
        // Initialize snake at center of board
        int startX = 12;  // Starting x coordinate (middle of board)
        int startY = 12;  // Starting y coordinate (middle of board)
        
        body.clear();
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Point(startX - i, startY));
        }
    }
    
    /**
     * Moves the snake one unit in its current direction.
     */
    public void move() {
        // Update direction
        direction = nextDirection;
        
        // Get current head position
        Point head = body.get(0);
        
        // Calculate new head position based on direction
        Point newHead = new Point(head.x, head.y);
        switch (direction) {
            case UP:
                newHead.y--;
                break;
            case DOWN:
                newHead.y++;
                break;
            case LEFT:
                newHead.x--;
                break;
            case RIGHT:
                newHead.x++;
                break;
        }
        
        // Add new head position
        body.add(0, newHead);
        
        // Remove tail (unless growing)
        body.remove(body.size() - 1);
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Get the tail position
        Point tail = body.get(body.size() - 1);
        
        // Add new segment at tail position
        body.add(tail);
    }
    
    /**
     * Sets the next direction for the snake.
     *
     * @param direction the new direction to set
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
     * @return a copy of the snake's body as a List of Points
     */
    public List<Point> getBody() {
        return new ArrayList<>(body);
    }
    
    /**
     * Draws the snake on the game board.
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
        nextDirection = direction;
    }
}