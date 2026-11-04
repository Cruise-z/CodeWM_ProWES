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
   * Constructor initializes game components and sets up the game panel.
   */
  public Game() {
    this.snake = new Snake();
    this.food = new Food();
    this.map = new Map(BOARD_WIDTH, BOARD_HEIGHT, UNIT_SIZE);
    this.score = new Score();
    this.running = false;

    this.setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
    this.setBackground(Color.BLACK);
    this.setFocusable(true);
    this.addKeyListener(new MyKeyAdapter());

    this.timer = new Timer(DELAY, this);
  }

  /**
   * Starts the game by initializing the game state and beginning the game loop.
   */
  public void start() {
    resetGame();
    this.timer.start();
  }

  /**
   * Resets the game state to its initial conditions.
   */
  private void resetGame() {
    this.snake.reset();
    this.food.generate(snake, map);
    this.score.reset();
    this.running = true;
  }

  /**
   * Updates the game state including snake movement, food consumption, and collision detection.
   */
  @Override
  public void actionPerformed(ActionEvent e) {
    if (running) {
      update();
    }
    repaint();
  }

  /**
   * Updates the game state.
   */
  private void update() {
    // Move snake
    snake.move();

    // Check if snake ate food
    if (food.isEaten(snake)) {
      snake.grow();
      food.generate(snake, map);
      score.update();
    }

    // Check for collisions
    if (map.checkCollision(snake)) {
      running = false;
      timer.stop();
    }
  }

  /**
   * Paints the game components on the screen.
   *
   * @param g Graphics object used for painting
   */
  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    draw(g);
  }

  /**
   * Draws the game elements (snake, food, score).
   *
   * @param g Graphics object used for drawing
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
      g.drawString(
          "Score: " + score.getScore(),
          (BOARD_WIDTH - metrics.stringWidth("Score: " + score.getScore())) / 2,
          g.getFont().getSize());
    } else {
      gameOver(g);
    }
  }

  /**
   * Displays the game over message.
   *
   * @param g Graphics object used for drawing
   */
  private void gameOver(Graphics g) {
    // Game Over text
    g.setColor(Color.RED);
    g.setFont(new Font("Arial", Font.BOLD, 50));
    FontMetrics metrics1 = getFontMetrics(g.getFont());
    g.drawString(
        "Game Over",
        (BOARD_WIDTH - metrics1.stringWidth("Game Over")) / 2,
        g.getFont().getSize());

    // Final score
    g.setColor(Color.RED);
    g.setFont(new Font("Arial", Font.BOLD, 20));
    FontMetrics metrics2 = getFontMetrics(g.getFont());
    g.drawString(
        "Score: " + score.getScore(),
        (BOARD_WIDTH - metrics2.stringWidth("Score: " + score.getScore())) / 2,
        g.getFont().getSize() * 3);
  }

  /**
   * Key adapter for handling keyboard input.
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
        case KeyEvent.VK_SPACE:
          if (!running) {
            start();
          }
          break;
      }
    }
  }
}