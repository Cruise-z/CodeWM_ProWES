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
 * Game orchestrates the main game loop and manages all game components.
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
  private GamePanel panel;
  private Timer timer;

  /**
   * Initializes a new game instance.
   */
  public Game() {
    initializeGame();
  }

  /**
   * Starts the game by creating the UI and beginning the game loop.
   */
  public void start() {
    setupUI();
    startGameLoop();
  }

  /**
   * Initializes game components.
   */
  private void initializeGame() {
    snake = new Snake();
    food = new Food();
    map = new Map();
    score = new Score();
    
    // Generate initial food position
    food.generate();
  }

  /**
   * Sets up the graphical user interface.
   */
  private void setupUI() {
    frame = new JFrame("Snake Game");
    panel = new GamePanel();
    frame.add(panel);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setResizable(false);
    frame.pack();
    frame.setVisible(true);
    frame.setLocationRelativeTo(null);
  }

  /**
   * Starts the game loop with a timer.
   */
  private void startGameLoop() {
    timer = new Timer(DELAY, e -> {
      update();
    });
    timer.start();
  }

  /**
   * Updates the game state each tick.
   */
  public void update() {
    // Move the snake
    snake.move();

    // Check if snake ate the food
    if (food.consume(snake.getHeadX(), snake.getHeadY())) {
      snake.grow();
      score.update();
      food.generate();
    }

    // Check for collisions
    if (map.checkCollision(snake)) {
      timer.stop();
      // Game over logic could be added here
    }

    // Repaint the panel
    panel.repaint();
  }

  /**
   * Panel for rendering the game elements.
   */
  class GamePanel extends JPanel {
    private static final long serialVersionUID = 1L;

    public GamePanel() {
      setBackground(Color.BLACK);
      setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
    }

    @Override
    protected void paintComponent(Graphics g) {
      super.paintComponent(g);
      draw(g);
    }

    private void draw(Graphics g) {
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
      g.drawString("Score: " + score.getValue(),
          (BOARD_WIDTH - metrics.stringWidth("Score: " + score.getValue())) / 2,
          g.getFont().getSize());
    }
  }
}