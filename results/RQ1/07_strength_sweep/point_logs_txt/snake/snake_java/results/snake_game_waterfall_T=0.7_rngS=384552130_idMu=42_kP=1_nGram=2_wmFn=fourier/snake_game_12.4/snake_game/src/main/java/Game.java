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
 * Game class orchestrates the Snake game lifecycle.
 */
public class Game extends JPanel {
  private static final int BOARD_WIDTH = 600;
  private static final int BOARD_HEIGHT = 600;
  private static final int UNIT_SIZE = 25;
  private static final int GAME_UNITS = (BOARD_WIDTH * BOARD_HEIGHT) / (UNIT_SIZE * UNIT_SIZE);
  private static final int DELAY = 100;

  private Snake snake;
  private Food food;
  private Map map;
  private Score score;
  private Timer timer;
  private boolean running;

  /**
   * Constructor initializes game components.
   */
  public Game() {
    this.setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
    this.setBackground(Color.BLACK);
    this.setFocusable(true);
    this.addKeyListener(new MyKeyAdapter());

    initGame();
  }

  /**
   * Initializes the game state.
   */
  public void initGame() {
    snake = new Snake();
    food = new Food();
    map = new Map();
    score = new Score();
    running = true;
    timer = new Timer(DELAY, e -> {
      if (running) {
        update();
      }
    });
    timer.start();
  }

  /**
   * Starts the game loop.
   */
  public void start() {
    initGame();
    repaint();
  }

  /**
   * Updates the game state.
   */
  public void update() {
    if (running) {
      snake.move();
      
      // Check if snake ate the food
      if (food != null && snake.getHead().equals(food.getPosition())) {
        snake.grow();
        food.generate();
        score.update();
      }
      
      // Check for collisions
      if (map.checkCollision(snake)) {
        running = false;
        timer.stop();
      }
      
      repaint();
    }
  }

  /**
   * Custom painting method for rendering game elements.
   *
   * @param g Graphics context
   */
  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    draw(g);
  }

  /**
   * Draws game elements on screen.
   *
   * @param g Graphics context
   */
  public void draw(Graphics g) {
    if (running) {
      // Draw grid lines
      g.setColor(Color.GRAY);
      for (int i = 0; i < BOARD_HEIGHT / UNIT_SIZE; i++) {
        g.drawLine(i * UNIT_SIZE, 0, i * UNIT_SIZE, BOARD_HEIGHT);
        g.drawLine(0, i * UNIT_SIZE, BOARD_WIDTH, i * UNIT_SIZE);
      }
      
      // Draw food
      if (food != null) {
        g.setColor(Color.RED);
        g.fillRect(food.getPosition().x, food.getPosition().y, UNIT_SIZE, UNIT_SIZE);
      }
      
      // Draw snake
      for (Point segment : snake.getBody()) {
        g.setColor(Color.GREEN);
        g.fillRect(segment.x, segment.y, UNIT_SIZE, UNIT_SIZE);
      }
      
      // Draw score
      g.setColor(Color.WHITE);
      g.setFont(new Font("Arial", Font.BOLD, 20));
      FontMetrics metrics = getFontMetrics(g.getFont());
      g.drawString("Score: " + score.getValue(), 
          (BOARD_WIDTH - metrics.stringWidth("Score: " + score.getValue())) / 2, 
          g.getFont().getSize());
    } else {
      // Game over screen
      gameOver(g);
    }
  }

  /**
   * Displays game over message.
   *
   * @param g Graphics context
   */
  public void gameOver(Graphics g) {
    // Game Over text
    g.setColor(Color.RED);
    g.setFont(new Font("Arial", Font.BOLD, 50));
    FontMetrics metrics1 = getFontMetrics(g.getFont());
    g.drawString("Game Over", 
        (BOARD_WIDTH - metrics1.stringWidth("Game Over")) / 2, 
        g.getFont().getSize());
    
    // Score text
    g.setColor(Color.WHITE);
    g.setFont(new Font("Arial", Font.BOLD, 20));
    FontMetrics metrics2 = getFontMetrics(g.getFont());
    g.drawString("Score: " + score.getValue(), 
        (BOARD_WIDTH - metrics2.stringWidth("Score: " + score.getValue())) / 2, 
        g.getFont().getSize() + 50);
  }

  /**
   * Key adapter for handling keyboard input.
   */
  private class MyKeyAdapter extends java.awt.event.KeyAdapter {
    @Override
    public void keyPressed(java.awt.event.KeyEvent e) {
      snake.setDirection(e.getKeyCode());
    }
  }
}