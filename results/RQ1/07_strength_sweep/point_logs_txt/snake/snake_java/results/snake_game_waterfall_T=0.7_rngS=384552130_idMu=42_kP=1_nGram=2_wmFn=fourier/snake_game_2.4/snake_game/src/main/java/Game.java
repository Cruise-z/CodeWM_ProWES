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

/**
 * Game orchestrates the main game loop and manages all game entities.
 */
public class Game {
  private static final int BOARD_WIDTH = 600;
  private static final int BOARD_HEIGHT = 600;
  private static final int UNIT_SIZE = 25;
  private static final int GAME_UNITS = (BOARD_WIDTH * BOARD_HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
  private static final int DELAY = 100;

  private Snake snake;
  private Food food;
  private Map map;
  private Score score;
  private JFrame frame;
  private Canvas canvas;
  private Timer timer;

  /**
   * Initializes a new game instance.
   */
  public Game() {
    initializeGame();
  }

  /**
   * Starts the game by initializing components and beginning the game loop.
   */
  public void start() {
    setupFrame();
    setupCanvas();
    setupTimer();
    frame.setVisible(true);
    frame.add(canvas);
    frame.pack();
    canvas.setFocusable(true);
    canvas.requestFocusInWindow();
  }

  /**
   * Initializes the game components including snake, food, map, and score.
   */
  private void initializeGame() {
    snake = new Snake();
    food = new Food();
    map = new Map();
    score = new Score();
    food.generate(snake, map);
  }

  /**
   * Sets up the main game frame.
   */
  private void setupFrame() {
    frame = new JFrame("Snake Game");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setResizable(false);
    frame.setLocationRelativeTo(null);
  }

  /**
   * Sets up the drawing canvas for the game.
   */
  private void setupCanvas() {
    canvas = new Canvas() {
      @Override
      public void paint(Graphics g) {
        super.paint(g);
        draw(g);
      }
    };
    canvas.setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
    canvas.setBackground(Color.BLACK);
  }

  /**
   * Sets up the game timer for updating the game state.
   */
  private void setupTimer() {
    timer = new Timer(DELAY, e -> {
      update();
      repaint();
    });
    timer.start();
  }

  /**
   * Updates the game state each tick.
   */
  private void update() {
    snake.move();
    if (food.consume(snake, map)) {
      snake.grow();
      score.update();
      food.generate(snake, map);
    }
    if (map.checkCollision(snake)) {
      timer.stop();
    }
  }

  /**
   * Draws the current game state.
   *
   * @param g the graphics context to draw on
   */
  private void draw(Graphics g) {
    if (timer.isRunning()) {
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
        g.fillRect(snake.getX(i), snake.getY(i), UNIT_SIZE, UNIT_SIZE);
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
   * Displays the game over screen.
   *
   * @param g the graphics context to draw on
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