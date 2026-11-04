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
    private static final Color SNAKE_COLOR = Color.GREEN;
    private static final int INITIAL_LENGTH = 3;
    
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
        
        // Initialize snake body with default position
        initializeBody();
    }
    
    /**
     * Initializes the snake body with default starting position.
     */
    private void initializeBody() {
        body.clear();
        int startX = 5;
        int startY = 5;
        
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Point(startX - i, startY));
        }
    }
    
    /**
     * Moves the snake in the current direction.
     */
    public void move() {
        direction = nextDirection;
        
        Point head = body.get(0);
        Point newHead = new Point(head);
        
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
        
        body.add(0, newHead);
        body.remove(body.size() - 1);
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        Point tail = body.get(body.size() - 1);
        body.add(new Point(tail));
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
     * Gets the entire snake body.
     *
     * @return list of points representing the snake body
     */
    public List<Point> getBody() {
        return new ArrayList<>(body);
    }
    
    /**
     * Draws the snake on the given graphics context.
     *
     * @param g the Graphics object to draw on
     */
    public void draw(Graphics g) {
        g.setColor(SNAKE_COLOR);
        for (Point segment : body) {
            g.fillRect(segment.x, segment.y, 1, 1);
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