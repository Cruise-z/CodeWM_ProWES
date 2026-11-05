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
   * Initializes the game components and sets up the GUI.
   */
  public void start() {
    // Initialize game components
    snake = new Snake();
    food = new Food();
    map = new Map();
    score = new Score();
    
    // Setup the frame
    frame = new JFrame("Snake Game");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setResizable(false);
    frame.setLayout(new BorderLayout());

    // Setup the game panel
    panel = new GamePanel();
    frame.add(panel, BorderLayout.CENTER);

    // Add key listener for input control
    frame.addKeyListener(new MyKeyAdapter(snake));

    frame.pack();

    // Center the window
    frame.setLocationRelativeTo(null);
    frame.setVisible(true);

    // Start the game loop
    startGameLoop();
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
    if (food.isEaten(snake.getHeadX(), snake.getHeadY())) {
      snake.grow();
      score.increase();
      food.generate(map);
    }

    // Check for collisions
    if (map.checkCollision(snake)) {
      // Game over logic can be added here
      timer.stop();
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
      this.setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
      this.setBackground(Color.BLACK);
      this.setFocusable(true);
    }

    @Override
    public void paintComponent(Graphics g) {
      super.paintComponent(g);
      draw(g);
    }

    private void draw(Graphics g) {
      // Draw the food
      food.draw(g);

      // Draw the snake
      snake.draw(g);

      // Draw the score
      score.draw(g);
    }
  }

  /**
   * Key adapter to handle keyboard input for snake direction.
   */
  class MyKeyAdapter extends java.awt.event.KeyAdapter {
    private Snake snake;

    public MyKeyAdapter(Snake snake) {
      this.snake = snake;
    }

    @Override
    public void keyPressed(java.awt.event.KeyEvent e) {
      switch(e.getKeyCode()) {
        case java.awt.event.KeyEvent.VK_UP:
          if (snake.getDirection() != Direction.DOWN) {
            snake.setDirection(Direction.UP);
          }
          break;
        case java.awt.event.KeyEvent.VK_DOWN:
          if (snake.getDirection() != Direction.UP) {
            snake.setDirection(Direction.DOWN);
          }
          break;
        case java.awt.event.KeyEvent.VK_LEFT:
          if (snake.getDirection() != Direction.RIGHT) {
            snake.setDirection(Direction.LEFT);
          }
          break;
        case java.awt.event.KeyEvent.VK_RIGHT:
          if (snake.getDirection() != Direction.LEFT) {
            snake.setDirection(Direction.RIGHT);
          }
          break;
      }
    }
  }
}