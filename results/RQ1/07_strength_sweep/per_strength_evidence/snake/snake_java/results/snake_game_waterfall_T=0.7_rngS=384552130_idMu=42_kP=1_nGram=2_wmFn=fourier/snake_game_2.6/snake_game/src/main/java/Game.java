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
  private boolean running;

  /**
   * Initializes a new game instance.
   */
  public Game() {
    snake = new Snake();
    food = new Food();
    map = new Map();
    score = new Score();
    running = false;
    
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
   * Starts the game loop.
   */
  public void start() {
    running = true;
    newFood();
    while (running) {
      update();
      try {
        Thread.sleep(DELAY);
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    }
  }

  /**
   * Updates the game state.
   */
  public void update() {
    if (running) {
      snake.move();
      checkFood();
      checkCollision();
      panel.repaint();
    }
  }

  /**
   * Generates a new food item.
   */
  public void newFood() {
    food.generate();
  }

  /**
   * Checks if the snake has eaten the food.
   */
  public void checkFood() {
    if (snake.getHeadX() == food.getX() && snake.getHeadY() == food.getY()) {
      snake.grow();
      score.update();
      newFood();
    }
  }

  /**
   * Checks for collisions with walls or itself.
   */
  public void checkCollision() {
    if (map.checkCollision(snake.getHeadX(), snake.getHeadY())) {
      running = false;
    }
  }

  /**
   * Panel for drawing the game elements.
   */
  class GamePanel extends JPanel {
    public GamePanel() {
      setBackground(Color.BLACK);
      setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
    }

    @Override
    public void paintComponent(Graphics g) {
      super.paintComponent(g);
      draw(g);
    }

    public void draw(Graphics g) {
      // Draw food
      g.setColor(Color.RED);
      g.fillRect(food.getX(), food.getY(), UNIT_SIZE, UNIT_SIZE);

      // Draw snake
      g.setColor(Color.GREEN);
      for (int i = 0; i < snake.getLength(); i++) {
        g.fillRect(snake.getBodyX(i), snake.getBodyY(i), UNIT_SIZE, UNIT_SIZE);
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