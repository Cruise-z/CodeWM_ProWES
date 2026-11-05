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
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.*;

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
  private final Timer timer;

  /**
   * Constructor for the Game class.
   * Initializes game components and sets up the game panel.
   */
  public Game() {
    snake = new Snake();
    food = new Food();
    map = new Map();
    score = new Score();

    this.setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
    this.setBackground(Color.BLACK);
    this.setFocusable(true);
    this.addKeyListener(new MyKeyAdapter());

    timer = new Timer(DELAY, this);
    timer.start();
  }

  /**
   * Starts the game by generating initial food and beginning the game loop.
   */
  public void start() {
    food.generate();
    timer.start();
  }

  /**
   * Updates the game state including snake movement, food consumption, and collision checking.
   */
  @Override
  public void actionPerformed(ActionEvent e) {
    update();
  }

  /**
   * Updates the game state including snake movement, food consumption, and collision checking.
   */
  public void update() {
    snake.move();
    
    if (food.isConsumed(snake.getHeadX(), snake.getHeadY())) {
      snake.grow();
      food.generate();
      score.update();
    }
    
    if (map.checkCollision(snake)) {
      timer.stop();
    }
    
    repaint();
  }

  /**
   * Paints the game components on the screen.
   *
   * @param g Graphics object for painting
   */
  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    draw(g);
  }

  /**
   * Draws the game elements including snake, food, and score.
   *
   * @param g Graphics object for drawing
   */
  public void draw(Graphics g) {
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
        "Score: " + score.getValue(),
        (BOARD_WIDTH - metrics.stringWidth("Score: " + score.getValue())) / 2,
        g.getFont().getSize());
  }

  /**
   * Handles keyboard input for snake direction changes.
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
      }
    }
  }
}