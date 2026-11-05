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
    food.generate(snake.getBody(), map);
    score.reset();
    timer.start();
  }

  /**
   * Updates the game state on each tick.
   * Moves the snake, checks for collisions, and handles food consumption.
   */
  @Override
  public void actionPerformed(ActionEvent e) {
    if (isRunning()) {
      snake.move();
      checkFood();
      checkCollisions();
    }
    repaint();
  }

  /**
   * Checks if the snake has eaten the food.
   * If so, grows the snake and generates new food.
   */
  private void checkFood() {
    if (snake.getHeadX() == food.getX() && snake.getHeadY() == food.getY()) {
      snake.grow();
      food.generate(snake.getBody(), map);
      score.increment();
    }
  }

  /**
   * Checks for collisions with walls or the snake's own body.
   * Ends the game if a collision is detected.
   */
  private void checkCollisions() {
    // Check if head collides with body
    for (int i = 1; i < snake.getBody().size(); i++) {
      if (snake.getHeadX() == snake.getBody().get(i).x && 
          snake.getHeadY() == snake.getBody().get(i).y) {
        timer.stop();
        return;
      }
    }

    // Check if head touches left border
    if (snake.getHeadX() < 0) {
      timer.stop();
      return;
    }

    // Check if head touches right border
    if (snake.getHeadX() >= BOARD_WIDTH) {
      timer.stop();
      return;
    }

    // Check if head touches top border
    if (snake.getHeadY() < 0) {
      timer.stop();
      return;
    }

    // Check if head touches bottom border
    if (snake.getHeadY() >= BOARD_HEIGHT) {
      timer.stop();
      return;
    }
  }

  /**
   * Determines if the game is currently running.
   *
   * @return true if the game is running, false otherwise
   */
  private boolean isRunning() {
    return timer.isRunning();
  }

  /**
   * Handles key events for changing snake direction.
   */
  private class MyKeyAdapter extends KeyAdapter {
    @Override
    public void keyPressed(KeyEvent e) {
      switch (e.getKeyCode()) {
        case KeyEvent.VK_UP:
          if (snake.getDirection() != 'D') {
            snake.setDirection('U');
          }
          break;
        case KeyEvent.VK_DOWN:
          if (snake.getDirection() != 'U') {
            snake.setDirection('D');
          }
          break;
        case KeyEvent.VK_LEFT:
          if (snake.getDirection() != 'R') {
            snake.setDirection('L');
          }
          break;
        case KeyEvent.VK_RIGHT:
          if (snake.getDirection() != 'L') {
            snake.setDirection('R');
          }
          break;
      }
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
   * Draws the snake, food, and score on the screen.
   *
   * @param g the Graphics object to draw on
   */
  private void draw(Graphics g) {
    if (isRunning()) {
      // Draw food
      g.setColor(Color.RED);
      g.fillOval(food.getX(), food.getY(), UNIT_SIZE, UNIT_SIZE);

      // Draw snake
      for (Point point : snake.getBody()) {
        g.setColor(Color.GREEN);
        g.fillRect(point.x, point.y, UNIT_SIZE, UNIT_SIZE);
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
   * Displays the game over message.
   *
   * @param g the Graphics object to draw on
   */
  private void gameOver(Graphics g) {
    // Game Over text
    g.setColor(Color.RED);
    g.setFont(new Font("Arial", Font.BOLD, 50));
    FontMetrics metrics1 = getFontMetrics(g.getFont());
    g.drawString("Game Over", (BOARD_WIDTH - metrics1.stringWidth("Game Over")) / 2, g.getFont().getSize());

    // Score text
    g.setColor(Color.WHITE);
    g.setFont(new Font("Arial", Font.BOLD, 20));
    FontMetrics metrics2 = getFontMetrics(g.getFont());
    g.drawString("Score: " + score.getValue(),
        (BOARD_WIDTH - metrics2.stringWidth("Score: " + score.getValue())) / 2,
        g.getFont().getSize() * 3);
  }
}