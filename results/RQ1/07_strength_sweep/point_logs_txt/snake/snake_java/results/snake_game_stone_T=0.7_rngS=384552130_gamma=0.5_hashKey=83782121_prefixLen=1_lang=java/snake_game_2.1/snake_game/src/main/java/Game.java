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

  /**
   * Constructor initializes game components and sets up the game panel.
   */
  public Game() {
    random = new Random();
    snake = new Snake();
    food = new Food(random);
    map = new Map(BOARD_WIDTH, BOARD_HEIGHT, UNIT_SIZE);
    score = new Score();

    this.setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
    this.setBackground(Color.BLACK);
    this.setFocusable(true);
    this.addKeyListener(new MyKeyAdapter());

    timer = new Timer(DELAY, this);
    timer.start();
  }

  /**
   * Starts the game by initializing the game state and starting the timer.
   */
  public void start() {
    // Initialize game state
    snake.reset();
    food.generate(snake.getBody());
    score.reset();
    timer.start();
  }

  /**
   * Updates the game state on each timer tick.
   */
  @Override
  public void actionPerformed(ActionEvent e) {
    update();
  }

  /**
   * Updates the game state including snake movement, food consumption,
   * collision detection, and score updates.
   */
  public void update() {
    // Move the snake
    snake.move();

    // Check if snake ate the food
    if (food.isEaten(snake.getHead())) {
      snake.grow();
      food.generate(snake.getBody());
      score.increment();
    }

    // Check for collisions
    if (map.checkCollision(snake.getHead(), snake.getBody())) {
      timer.stop();
    }

    repaint();
  }

  /**
   * Paints the game components on the screen.
   *
   * @param g The graphics context to draw on
   */
  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    draw(g);
  }

  /**
   * Draws the snake, food, and score on the screen.
   *
   * @param g The graphics context to draw on
   */
  public void draw(Graphics g) {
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
  }

  /**
   * Handles keyboard input for changing snake direction.
   */
  private class MyKeyAdapter extends KeyAdapter {
    @Override
    public void keyPressed(KeyEvent e) {
      switch (e.getKeyCode()) {
        case KeyEvent.VK_UP:
          if (snake.getDirection() != Direction.DOWN) {
            snake.setDirection(Direction.UP);
          }
          break;
        case KeyEvent.VK_DOWN:
          if (snake.getDirection() != Direction.UP) {
            snake.setDirection(Direction.DOWN);
          }
          break;
        case KeyEvent.VK_LEFT:
          if (snake.getDirection() != Direction.RIGHT) {
            snake.setDirection(Direction.LEFT);
          }
          break;
        case KeyEvent.VK_RIGHT:
          if (snake.getDirection() != Direction.LEFT) {
            snake.setDirection(Direction.RIGHT);
          }
          break;
      }
    }
  }
}