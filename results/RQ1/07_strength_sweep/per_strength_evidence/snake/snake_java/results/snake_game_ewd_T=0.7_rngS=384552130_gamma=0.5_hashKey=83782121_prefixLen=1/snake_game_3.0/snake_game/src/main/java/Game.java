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
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

import javax.swing.*;

/**
 * Game orchestrates the snake game by managing the snake, food, map, and score.
 * It handles the game loop and user input.
 */
public class Game extends JPanel implements ActionListener {
    private static final int BOARD_WIDTH = 600;
    private static final int BOARD_HEIGHT = 600;
    private static final int UNIT_SIZE = 25;
    private static final int GAME_UNITS = (BOARD_WIDTH * BOARD_HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
    private static final int DELAY = 100;

    private final Snake snake;
    private final Food food;
    private final Map map;
    private final Score score;
    private final Timer timer;
    private final Random random;
    
    private boolean running;
    private boolean gameOver;

    /**
     * Constructor for the Game class.
     * Initializes all game components and sets up the game panel.
     */
    public Game() {
        random = new Random();
        snake = new Snake();
        food = new Food(random, UNIT_SIZE, BOARD_WIDTH, BOARD_HEIGHT);
        map = new Map(BOARD_WIDTH, BOARD_HEIGHT, UNIT_SIZE);
        score = new Score();
        
        this.setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(new MyKeyAdapter());
        
        timer = new Timer(DELAY, this);
        running = false;
        gameOver = false;
    }

    /**
     * Starts the game by initializing the game state and starting the timer.
     */
    public void start() {
        resetGame();
        timer.start();
        running = true;
    }

    /**
     * Resets the game state to initial conditions.
     */
    private void resetGame() {
        snake.reset();
        food.generate();
        score.reset();
        gameOver = false;
        repaint();
    }

    /**
     * Updates the game state.
     * This method is called by the timer and handles game logic updates.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (running && !gameOver) {
            update();
        }
        repaint();
    }

    /**
     * Updates the game state including snake movement, food consumption, and collision detection.
     */
    private void update() {
        // Move the snake
        snake.move();
        
        // Check if snake ate the food
        if (food.consume(snake.getHead())) {
            snake.grow();
            score.update();
            food.generate();
        }
        
        // Check for collisions
        if (map.checkCollision(snake)) {
            running = false;
            gameOver = true;
        }
    }

    /**
     * Paints the game components on the screen.
     *
     * @param g the Graphics object to protect
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    /**
     * Draws the game elements on the screen.
     *
     * @param g the Graphics object to use for drawing
     */
    private void draw(Graphics g) {
        if (running) {
            // Draw food
            food.draw(g);
            
            // Draw snake
            snake.draw(g);
            
            // Draw score
            score.draw(g);
        } else {
            if (gameOver) {
                // Draw game over message
                g.setColor(Color.RED);
                g.setFont(new Font("Arial", Font.BOLD, 75));
                FontMetrics metrics1 = getFontMetrics(g.getFont());
                g.drawString("Game Over", (BOARD_WIDTH - metrics1.stringWidth("Game Over")) / 2, g.getFont().getSize());
                
                // Draw final score
                g.setColor(Color.RED);
                g.setFont(new Font("Arial", Font.BOLD, 20));
                FontMetrics metrics2 = getFontMetrics(g.getFont());
                g.drawString("Score: " + score.getValue(), (BOARD_WIDTH - metrics2.stringWidth("Score: " + score.getValue())) / 2, g.getFont().getSize() + 50);
            }
        }
    }

    /**
     * Key adapter for handling keyboard input.
     */
    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (!running) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    start();
                }
            } else {
                switch(e.getKeyCode()) {
                    case KeyEvent.VK_UP:
                        snake.setDirection(Direction.UP);
                        break;
                    case KeyEvent.VK_DOWN:
                        snake.setDirection(Direction.DOWN);
                        break;
                    case KeyEvent.VK_LEFT:
                        snake.setDirection(Direction.LEFT);
                        break;
                    case KeyEvent.VK_RIGHT:
                        snake.setDirection(Direction.RIGHT);
                        break;
                }
            }
        }
    }
}