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
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/**
 * Game orchestrates the main game loop and manages the game state.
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
    private boolean running;

    /**
     * Constructor initializes game components.
     */
    public Game() {
        snake = new Snake();
        food = new Food();
        map = new Map(BOARD_WIDTH, BOARD_HEIGHT, UNIT_SIZE);
        score = new Score();
        running = false;

        this.setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(new MyKeyAdapter());

        timer = new Timer(DELAY, this);
    }

    /**
     * Starts the game by initializing the game state and beginning the game loop.
     */
    public void start() {
        running = true;
        snake.reset();
        food.generate(snake);
        score.reset();
        timer.start();
        repaint();
    }

    /**
     * Updates the game state.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            snake.move();
            checkFood();
            checkCollision();
            repaint();
        }
    }

    /**
     * Checks if the snake has eaten the food.
     */
    private void checkFood() {
        if (snake.getHeadX() == food.getX() && snake.getHeadY() == food.getY()) {
            snake.grow();
            food.generate(snake);
            score.update();
        }
    }

    /**
     * Checks for collisions with walls or the snake's own body.
     */
    private void checkCollision() {
        // Check collision with body
        for (int i = snake.getBodyLength(); i > 0; i--) {
            if (snake.getHeadX() == snake.getBodyX(i) && snake.getHeadY() == snake.getBodyY(i)) {
                running = false;
                break;
            }
        }

        // Check collision with wall
        if (map.checkCollision(snake.getHeadX(), snake.getHeadY())) {
            running = false;
        }

        if (!running) {
            timer.stop();
        }
    }

    /**
     * Key listener for handling keyboard input.
     */
    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch(e.getKeyCode()) {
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

    /**
     * Paints the game elements.
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    /**
     * Draws the game elements.
     */
    private void draw(Graphics g) {
        if (running) {
            // Draw food
            g.setColor(Color.RED);
            g.fillOval(food.getX(), food.getY(), UNIT_SIZE, UNIT_SIZE);

            // Draw snake
            for (int i = 0; i < snake.getBodyLength(); i++) {
                if (i == 0) {
                    g.setColor(Color.GREEN);
                } else {
                    g.setColor(Color.LIGHT_GRAY);
                }
                g.fillRect(snake.getBodyX(i), snake.getBodyY(i), UNIT_SIZE, UNIT_SIZE);
            }

            // Draw score
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            FontMetrics metrics = getFontMetrics(g.getFont());
            g.drawString("Score: " + score.getScore(),
                    (BOARD_WIDTH - metrics.stringWidth("Score: " + score.getScore())) / 2,
                    g.getFont().getSize());
        } else {
            gameOver(g);
        }
    }

    /**
     * Displays the game over screen.
     */
    private void gameOver(Graphics g) {
        // Game Over text
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        FontMetrics metrics1 = getFontMetrics(g.getFont());
        g.drawString("Game Over",
                (BOARD_WIDTH - metrics1.stringWidth("Game Over")) / 2,
                g.getFont().getSize());

        // Score text
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        FontMetrics metrics2 = getFontMetrics(g.getFont());
        g.drawString("Score: " + score.getScore(),
                (BOARD_WIDTH - metrics2.stringWidth("Score: " + score.getScore())) / 2,
                g.getFont().getSize() + 50);
    }
}