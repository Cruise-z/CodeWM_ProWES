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
 * Game class orchestrates the main game loop and manages game components.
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
   * Initializes the game components and sets up the GUI.
   */
  public void start() {
    // Initialize game components
    snake = new Snake();
    food = new Food(BOARD_WIDTH, BOARD_HEIGHT, UNIT_SIZE);
    map = new Map(BOARD_WIDTH, BOARD_HEIGHT, UNIT_SIZE);
    score = new Score();

    // Setup GUI
    frame = new JFrame("Snake Game");
    panel = new GamePanel(snake, food, map, score);
    frame.add(panel);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setResizable(false);
    frame.pack();
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);

    // Start game loop
    timer = new Timer(DELAY, e -> update());
    timer.start();
  }

  /**
   * Updates the game state each cycle.
   */
  public void update() {
    // Move snake
    snake.move();

    // Check if snake ate food
    if (food.isEaten(snake.getHeadX(), snake.getHeadY())) {
      snake.grow();
      food.generate();
      score.update();
    }

    // Check for collisions
    if (map.checkCollision(snake)) {
      timer.stop();
      frame.dispose();
      System.out.println("Game Over! Final Score: " + score.getValue());
      return;
    }

    // Repaint the panel
    panel.repaint();
  }
}