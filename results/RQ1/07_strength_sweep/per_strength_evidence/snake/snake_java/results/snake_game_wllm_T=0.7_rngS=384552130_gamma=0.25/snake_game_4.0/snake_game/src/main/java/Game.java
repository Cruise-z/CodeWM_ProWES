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

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Game class orchestrates the overall game lifecycle including snake movement,
 * food generation, collision detection, and scoring.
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
    private Timer timer;
    private boolean running;

    /**
     * Constructor for the Game class.
     * Initializes game components and sets up the game panel.
     */
    public Game() {
        snake = new Snake();
        food = new Food();
        map = new Map();
        score = new Score();
        
        this.setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(new MyKeyAdapter());

        start();
    }

    /**
     * Starts the game by initializing the game state and starting the game loop.
     */
    public void start() {
        running = true;
        timer = new Timer(DELAY, this);
        timer.start();
    }

    /**
     * Paints the game components on the screen.
     *
     * @param g Graphics object used for drawing
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    /**
     * Draws the game elements on the screen.
     *
     * @param g Graphics object used for drawing
     */
    public void draw(Graphics g) {
        if (running) {
            // Draw grid lines (optional visual aid)
            g.setColor(Color.GRAY);
            for (int i = 0; i < BOARD_HEIGHT / UNIT_SIZE; i++) {
                g.drawLine(i * UNIT_SIZE, 0, i * UNIT_SIZE, BOARD_HEIGHT);
                g.drawLine(0, i * UNIT_SIZE, BOARD_WIDTH, i * UNIT_SIZE);
            }

            // Draw food
            g.setColor(Color.RED);
            g.fillOval(food.getX(), food.getY(), UNIT_SIZE, UNIT_SIZE);

            // Draw snake
            for (int i = 0; i < snake.getLength(); i++) {
                if (i == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(new Color(45, 180, 0));
                }
                g.fillRect(snake.getX()[i], snake.getY()[i], UNIT_SIZE, UNIT_SIZE);
            }

            // Draw score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score.getValue(),
                         (BOARD_WIDTH - metrics.stringWidth("Score: " + score.getValue())) / 2,
                         g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    /**
     * Updates the game state including snake movement, food consumption,
     * collision detection, and scoring.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            snake.move();
            food.generate();
            checkFood();
            checkCollisions();
            score.update(snake.getLength());
        }
        repaint();
    }

    /**
     * Checks if the snake has eaten the food and grows the snake if so.
     */
    public void checkFood() {
        if ((snake.getX()[0] == food.getX()) && (snake.getY()[0] == food.getY())) {
            snake.grow();
            food.generate();
        }
    }

    /**
     * Checks for collisions with walls, self, or other obstacles.
     */
    public void checkCollisions() {
        // Check if head collides with body
        for (int i = snake.getLength(); i > 0; i--) {
            if ((snake.getX()[0] == snake.getX()[i]) && (snake.getY()[0] == snake.getY()[i])) {
                running = false;
                break;
            }
        }

        // Check if head touches left border
        if (snake.getX()[0] < 0) {
            running = false;
        }

        // Check if head touches right border
        if (snake.getX()[0] >= BOARD_WIDTH) {
            running = false;
        }

        // Check if head touches top border
        if (snake.getY()[0] < 0) {
            running = false;
        }

        // Check if head touches bottom border
        if (snake.getY()[0] >= BOARD_HEIGHT) {
            running = false;
        }

        if (!running) {
            timer.stop();
        }
    }

    /**
     * Displays the game over screen.
     *
     * @param g Graphics object used for drawing
     */
    public void gameOver(Graphics g) {
        // Score
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics1 = getFontMetrics(g.getFont());
        g.drawString("Score: " + score.getValue(),
                     (BOARD_WIDTH - metrics1.stringWidth("Score: " + score.getValue())) / 2,
                     g.getFont().getSize());

        // Game Over text
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 75));
        FontMetrics metrics2 = getFontMetrics(g.getFont());
        g.drawString("Game Over", (BOARD_WIDTH - metrics2.stringWidth("Game Over")) / 2,
                     g.getFont().getSize() * 2);
    }

    /**
     * Key adapter for handling keyboard input.
     */
    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_UP:
                    snake.setDirection('U');
                    break;
                case KeyEvent.VK_DOWN:
                    snake.setDirection('D');
                    break;
                case KeyEvent.VK_LEFT:
                    snake.setDirection('L');
                    break;
                case KeyEvent.VK_RIGHT:
                    snake.setDirection('R');
                    break;
            }
        }
    }
}