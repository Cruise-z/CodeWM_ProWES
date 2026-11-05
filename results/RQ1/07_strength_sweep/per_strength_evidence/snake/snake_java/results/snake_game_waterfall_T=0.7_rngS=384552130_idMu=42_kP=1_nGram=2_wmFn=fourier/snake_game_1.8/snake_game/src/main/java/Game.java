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
  }

  /**
   * Initializes the game components.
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
    frame.setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setResizable(false);
  }

  /**
   * Sets up the drawing canvas.
   */
  private void setupCanvas() {
    canvas = new Canvas();
    canvas.setBackground(Color.BLACK);
    canvas.setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
    canvas.setFocusable(true);
    frame.add(canvas);
  }

  /**
   * Sets up the game timer for continuous updates.
   */
  private void setupTimer() {
    timer = new Timer(DELAY, e -> {
      update();
      repaint();
    });
    timer.start();
  }

  /**
   * Updates the game state.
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
   * Repaints the game canvas.
   */
  private void repaint() {
    canvas.repaint();
  }
}