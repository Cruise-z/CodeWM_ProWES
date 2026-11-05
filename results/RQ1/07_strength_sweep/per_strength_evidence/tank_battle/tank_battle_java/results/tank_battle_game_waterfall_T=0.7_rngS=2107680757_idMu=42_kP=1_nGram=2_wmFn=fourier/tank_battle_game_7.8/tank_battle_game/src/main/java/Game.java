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
    Bullet[] newBullets = new Bullet[0];
    for (Bullet bullet : bullets) {
      bullet.move();
      // Only keep bullets that are still within map boundaries
      if (isWithinBoundaries(bullet)) {
        newBullets = Arrays.copyOf(newBullets, newBullets.length + 1);
        newBullets[newBullets.length - 1] = bullet;
      }
    }
    bullets = newBullets;
  }

  /**
   * Checks if a bullet is within map boundaries.
   *
   * @param bullet The bullet to check
   * @return true if bullet is within boundaries, false otherwise
   */
  private boolean isWithinBoundaries(Bullet bullet) {
    return map.getBoundaries().contains(bullet.getX(), bullet.getY());
  }

  /**
   * Detects collisions between game entities.
   */
  private void detectCollisions() {
    // Detect collisions between bullets and tanks
    collisionDetector.detectCollisions(bullets, enemies, player);
    
    // Detect collisions between tanks and map boundaries
    for (Tank tank : enemies) {
      collisionDetector.checkBoundaryCollision(tank, map.getBoundaries());
    }
    collisionDetector.checkBoundaryCollision(player, map.getBoundaries());
  }
}