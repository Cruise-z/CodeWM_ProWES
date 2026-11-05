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
   * Constructor for Game class.
   * Initializes game components and sets up the game panel.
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
   * Update the game state.
   */
  public void update() {
    if (running) {
      snake.move();
      checkFood();
      checkCollision();
      score.update(snake.getLength());
    }
  }

  /**
   * Check if snake ate the food.
   */
  private void checkFood() {
    if (snake.getX()[0] == food.getX() && snake.getY()[0] == food.getY()) {
      snake.grow();
      food.generate(snake, map);
      score.increase();
    }
  }

  /**
   * Check for collisions.
   */
  private void checkCollision() {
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
   * Paint the game components.
   *
   * @param g Graphics object for painting
   */
  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    draw(g);
  }

  /**
   * Draw the game elements.
   *
   * @param g Graphics object for drawing
   */
  private void draw(Graphics g) {
    if (running) {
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
   * Display game over message.
   *
   * @param g Graphics object for drawing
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
            g.getFont().getSize() + 50);
  }

  /**
   * Handle action events (timer).
   *
   * @param e ActionEvent object
   */
  @Override
  public void actionPerformed(ActionEvent e) {
    if (running) {
      update();
    }
    repaint();
  }

  /**
   * Key adapter for handling keyboard input.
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
}