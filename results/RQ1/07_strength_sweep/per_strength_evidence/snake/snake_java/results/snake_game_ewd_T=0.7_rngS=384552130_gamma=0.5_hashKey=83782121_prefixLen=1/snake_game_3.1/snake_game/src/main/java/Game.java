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
     * Constructs a new Game instance.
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
        food.generate(UNIT_SIZE, BOARD_WIDTH, BOARD_HEIGHT);
        score.reset();
        gameOver = false;
    }
    
    /**
     * Updates the game state on each tick.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (running && !gameOver) {
            update();
        }
        repaint();
    }
    
    /**
     * Updates all game components including snake movement, food consumption,
     * collision detection, and scoring.
     */
    private void update() {
        // Move snake
        snake.move();
        
        // Check if snake ate food
        if (food.isEaten(snake.getHead())) {
            snake.grow();
            food.generate(UNIT_SIZE, BOARD_WIDTH, BOARD_HEIGHT);
            score.update();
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
     * @param g the Graphics object to draw on
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }
    
    /**
     * Draws all game elements including snake, food, and score.
     *
     * @param g the Graphics object to draw on
     */
    private void draw(Graphics g) {
        if (running) {
            // Draw food
            food.draw(g);
            
            // Draw snake
            snake.draw(g);
            
            // Draw score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score.getValue(), 
                        (BOARD_WIDTH - metrics.stringWidth("Score: " + score.getValue())) / 2, 
                        g.getFont().getSize());
        } else {
            if (gameOver) {
                gameOver(g);
            }
        }
    }
    
    /**
     * Displays the game over message.
     *
     * @param g the Graphics object to draw on
     */
    private void gameOver(Graphics g) {
        // Game Over text
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 50));
        FontMetrics metrics1 = getFontMetrics(g.getFont());
        g.drawString("Game Over", 
                    (BOARD_WIDTH - metrics1.stringWidth("Game Over")) / 2, 
                    g.getFont().getSize());
        
        // Score text
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        FontMetrics metrics2 = getFontMetrics(g.getFont());
        g.drawString("Score: " + score.getValue(), 
                    (BOARD_WIDTH - metrics2.stringWidth("Score: " + score.getValue())) / 2, 
                    g.getFont().getSize() + 50);
    }
    
    /**
     * Handles keyboard input for controlling the snake.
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