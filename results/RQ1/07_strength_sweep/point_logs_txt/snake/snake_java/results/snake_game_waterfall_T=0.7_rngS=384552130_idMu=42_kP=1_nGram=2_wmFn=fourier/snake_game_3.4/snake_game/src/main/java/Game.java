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
 * Game orchestrates the main game loop and manages all game components.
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
     * Initializes a new Game instance.
     */
    public Game() {
        this.snake = new Snake();
        this.food = new Food();
        this.map = new Map();
        this.score = new Score();
        this.running = false;

        this.setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(new MyKeyAdapter());

        start();
    }

    /**
     * Starts the game loop.
     */
    public void start() {
        running = true;
        food.generate();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    /**
     * Updates the game state on each tick.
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
            food.generate();
            score.update();
        }
    }

    /**
     * Checks for collisions with walls or itself.
     */
    private void checkCollision() {
        if (map.checkCollision(snake.getHeadX(), snake.getHeadY())) {
            running = false;
            timer.stop();
        }
    }

    /**
     * Custom KeyAdapter to handle keyboard input for snake direction.
     */
    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_UP:
                    snake.setDirection(Snake.Direction.UP);
                    break;
                case KeyEvent.VK_DOWN:
                    snake.setDirection(Snake.Direction.DOWN);
                    break;
                case KeyEvent.VK_LEFT:
                    snake.setDirection(Snake.Direction.LEFT);
                    break;
                case KeyEvent.VK_RIGHT:
                    snake.setDirection(Snake.Direction.RIGHT);
                    break;
            }
        }
    }
}