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

import java.util.Arrays;

/**
 * Game class orchestrates the main game loop and manages all game entities.
 */
public class Game {
  private Tank player;
  private Tank[] enemies;
  private Bullet[] bullets;
  private Map map;
  private CollisionDetector collisionDetector;
  private ScoreBoard scoreBoard;

  /**
   * Default constructor initializes game components.
   */
  public Game() {
    this.player = new Tank(100, 100);
    this.enemies = new Tank[]{new Tank(500, 500), new Tank(600, 600)};
    this.bullets = new Bullet[0];
    this.map = new Map();
    this.collisionDetector = new CollisionDetector();
    this.scoreBoard = new ScoreBoard();
  }

  /**
   * Runs the main game loop.
   */
  public void run() {
    // Game loop
    while (true) {
      // Move player tank
      player.move();

      // Move enemy tanks
      for (Tank enemy : enemies) {
        enemy.move();
      }

      // Move bullets
      moveBullets();

      // Detect collisions
      detectCollisions();

      // Update score
      scoreBoard.updateScore();

      // Brief pause to control game speed
      try {
        Thread.sleep(100);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        break;
      }
    }
  }

  /**
   * Moves all bullets in the game.
   */
  private void moveBullets() {
    Bullet[] newBullets = new Bullet[bullets.length];
    int index = 0;
    
    for (Bullet bullet : bullets) {
      bullet.move();
      
      // Only keep bullets that are still within map boundaries
      if (isWithinBounds(bullet)) {
        newBullets[index++] = bullet;
      }
    }
    
    // Shrink array if necessary
    bullets = Arrays.copyOf(newBullets, index);
  }

  /**
   * Checks if a bullet is within map bounds.
   *
   * @param bullet The bullet to check
   * @return true if bullet is within bounds, false otherwise
   */
  private boolean isWithinBounds(Bullet bullet) {
    return map.getBoundaries().contains(bullet.getX(), bullet.getY());
  }

  /**
   * Detects collisions between game entities.
   */
  private void detectCollisions() {
    // Detect collisions between bullets and enemies
    for (int i = 0; i < bullets.length; i++) {
      Bullet bullet = bullets[i];
      for (int j = 0; j < enemies.length; j++) {
        Tank enemy = enemies[j];
        if (collisionDetector.isColliding(bullet, enemy)) {
          // Remove the bullet and enemy upon collision
          bullets = removeElementAt(bullets, i);
          enemies = removeElementAt(enemies, j);
          
          // Update score
          scoreBoard.updateScore();
          
          // Break since current bullet was removed
          break;
        }
      }
    }
    
    // Detect collisions between player and enemies
    for (Tank enemy : enemies) {
      if (collisionDetector.isColliding(player, enemy)) {
        // Game over logic could be added here
        System.out.println("Game Over!");
        System.exit(0);
      }
    }
  }

  /**
   * Removes an element at the specified index from an array.
   *
   * @param array The input array
   * @param index The index of the element to remove
   * @param <T> The type of elements in the array
   * @return A new array with the element removed
   */
  private <T> T[] removeElementAt(T[] array, int index) {
    @SuppressWarnings("unchecked")
    T[] newArray = Arrays.copyOf(array, array.length - 1);
    System.arraycopy(array, index + 1, newArray, index, array.length - index - 1);
    return newArray;
  }
}