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
    private final int unitSize;
    
    /**
     * Constructor for the Snake class.
     * Initializes the snake with a default position and direction.
     *
     * @param unitSize the size of each unit of the snake
     */
    public Snake(int unitSize) {
        this.unitSize = unitSize;
        this.body = new ArrayList<>();
        this.direction = Direction.RIGHT;
        initializeBody();
    }
    
    /**
     * Initializes the snake's body at the starting position.
     */
    private void initializeBody() {
        // Initialize snake at the center of the board
        int startX = 12 * unitSize; // Starting x position (middle of board)
        int startY = 12 * unitSize; // Starting y position (middle of board)
        
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Point(startX - i * unitSize, startY));
        }
    }
    
    /**
     * Moves the snake in the current direction.
     */
    public void move() {
        Point head = body.get(0);
        Point newHead = new Point(head);
        
        switch (direction) {
            case UP:
                newHead.y -= unitSize;
                break;
            case DOWN:
                newHead.y += unitSize;
                break;
            case LEFT:
                newHead.x -= unitSize;
                break;
            case RIGHT:
                newHead.x += unitSize;
                break;
        }
        
        body.add(0, newHead);
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        Point tail = body.get(body.size() - 1);
        body.add(new Point(tail));
    }
    
    /**
     * Sets the direction of the snake.
     *
     * @param direction the new direction for the snake
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.direction = direction;
        }
    }
    
    /**
     * Gets the head of the snake.
     *
     * @return the head of the snake as a Point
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
     * Draws the snake on the screen.
     *
     * @param g the Graphics object to use for drawing
     */
    public void draw(Graphics g) {
        g.setColor(SNAKE_COLOR);
        for (Point segment : body) {
            g.fillRect(segment.x, segment.y, unitSize, unitSize);
        }
    }
    
    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        body.clear();
        direction = Direction.RIGHT;
        initializeBody();
    }
}