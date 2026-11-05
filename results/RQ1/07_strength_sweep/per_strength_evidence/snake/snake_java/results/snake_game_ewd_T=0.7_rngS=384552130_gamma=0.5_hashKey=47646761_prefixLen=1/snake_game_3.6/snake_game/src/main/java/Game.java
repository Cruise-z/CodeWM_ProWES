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
 * Game orchestrates the snake game components including the snake, food, map, and score.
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
  private boolean running = false;

  /**
   * Constructor initializes game components.
   */
  public Game() {
    this.snake = new Snake();
    this.food = new Food();
    this.map = new Map();
    this.score = new Score();

    this.setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
    this.setBackground(Color.BLACK);
    this.setFocusable(true);
    this.addKeyListener(new MyKeyAdapter());

    initGame();
  }

  /**
   * Initialize the game state.
   */
  public void initGame() {
    snake.reset();
    food.generate(snake, map);
    score.reset();
    running = true;
    timer = new Timer(DELAY, this);
    timer.start();
  }

  /**
   * Start the game.
   */
  public void start() {
    initGame();
  }

  /**
   * Update game state.
   */
  @Override
  public void actionPerformed(ActionEvent e) {
    if (running) {
      snake.move();
      checkFood();
      checkCollisions();
      repaint();
    }
  }

  /**
   * Check if snake ate food.
   */
  private void checkFood() {
    if (snake.getHead().equals(food.getPosition())) {
      snake.grow();
      score.update();
      food.generate(snake, map);
    }
  }

  /**
   * Check for collisions.
   */
  private void checkCollisions() {
    if (map.checkCollision(snake)) {
      running = false;
      timer.stop();
    }
  }

  /**
   * Handle key events for snake direction.
   */
  private class MyKeyAdapter extends KeyAdapter {
    @Override
    public void keyPressed(KeyEvent e) {
      switch (e.getKeyCode()) {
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

  /**
   * Direction enum for snake movement.
   */
  public enum Direction {
    UP, DOWN, LEFT, RIGHT
  }
}