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
 * Game class orchestrates the snake game.
 * It manages the game loop, snake movement, food generation, collision detection,
 * and score updates.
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
    running = false;

    setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
    setBackground(Color.BLACK);
    setFocusable(true);
    addKeyListener(new MyKeyAdapter());

    // Initialize food position
    food.generate();
  }

  /**
   * Starts the game.
   * Initializes the game state and begins the game loop.
   */
  public void start() {
    if (!running) {
      running = true;
      timer = new Timer(DELAY, this);
      timer.start();
    }
  }

  /**
   * Updates the game state.
   * This method is called by the game timer and handles snake movement,
   * food consumption, collision detection, and score updates.
   */
  @Override
  public void actionPerformed(ActionEvent e) {
    if (running) {
      // Move snake
      snake.move();

      // Check if food is eaten
      if (food.consume(snake.getHeadX(), snake.getHeadY())) {
        snake.grow();
        score.update();
        food.generate();
      }

      // Check for collisions
      if (map.checkCollision(snake)) {
        running = false;
        timer.stop();
      }
    }

    repaint();
  }

  /**
   * Paints the game components.
   * Draws the snake, food, and score on the game board.
   *
   * @param g Graphics object used for drawing
   */
  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    draw(g);
  }

  /**
   * Draws the game elements.
   * Renders the snake, food, and score on the game board.
   *
   * @param g Graphics object used for drawing
   */
  private void draw(Graphics g) {
    if (running) {
      // Draw food
      g.setColor(Color.RED);
      g.fillOval(food.getX(), food.getY(), UNIT_SIZE, UNIT_SIZE);

      // Draw snake
      g.setColor(Color.GREEN);
      for (int i = 0; i < snake.getLength(); i++) {
        g.fillRect(snake.getX(i), snake.getY(i), UNIT_SIZE, UNIT_SIZE);
      }

      // Draw score
      g.setColor(Color.WHITE);
      g.setFont(new Font("Arial", Font.BOLD, 20));
      FontMetrics metrics = getFontMetrics(g.getFont());
      g.drawString(
          "Score: " + score.getScore(),
          (BOARD_WIDTH - metrics.stringWidth("Score: " + score.getScore())) / 2,
          g.getFont().getSize()
      );
    } else {
      // Game over message
      g.setColor(Color.RED);
      g.setFont(new Font("Arial", Font.BOLD, 30));
      FontMetrics metrics1 = getFontMetrics(g.getFont());
      g.drawString(
          "Game Over",
          (BOARD_WIDTH - metrics1.stringWidth("Game Over")) / 2,
          g.getFont().getSize()
      );

      g.setColor(Color.WHITE);
      g.setFont(new Font("Arial", Font.BOLD, 20));
      FontMetrics metrics2 = getFontMetrics(g.getFont());
      g.drawString(
          "Score: " + score.getScore(),
          (BOARD_WIDTH - metrics2.stringWidth("Score: " + score.getScore())) / 2,
          g.getFont().getSize() + 50
      );
    }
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
        case KeyEvent.VK_SPACE:
          if (!running) {
            restart();
          }
          break;
      }
    }
  }

  /**
   * Restarts the game.
   * Resets the game state and starts a new game.
   */
  private void restart() {
    snake.reset();
    food.generate();
    score.reset();
    running = true;
    timer.restart();
  }
}