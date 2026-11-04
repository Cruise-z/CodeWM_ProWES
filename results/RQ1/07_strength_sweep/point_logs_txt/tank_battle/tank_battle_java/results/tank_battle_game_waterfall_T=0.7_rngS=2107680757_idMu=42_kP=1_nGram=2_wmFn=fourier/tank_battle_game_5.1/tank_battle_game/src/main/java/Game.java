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
    this.map = new Map();
    this.player = new Tank(100, 100);
    this.enemies = new Tank[]{new Tank(200, 200), new Tank(300, 300)};
    this.bullets = new Bullet[0];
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
      collisionDetector.detectCollisions(player, enemies, bullets, map);

      // Update score
      scoreBoard.updateScore();

      // Break condition for demonstration (in real game, this would be based on game state)
      break;
    }
  }

  /**
   * Moves all bullets in the game.
   */
  private void moveBullets() {
    // Create a new array for updated bullets
    Bullet[] updatedBullets = new Bullet[0];

    // Move each bullet and keep those still in bounds
    for (Bullet bullet : bullets) {
      bullet.move();
      
      // Only keep bullets within map boundaries
      if (isWithinBounds(bullet)) {
        updatedBullets = Arrays.copyOf(updatedBullets, updatedBullets.length + 1);
        updatedBullets[updatedBullets.length - 1] = bullet;
      }
    }
    
    bullets = updatedBullets;
  }

  /**
   * Checks if a bullet is within map boundaries.
   *
   * @param bullet The bullet to check
   * @return true if bullet is within boundaries, false otherwise
   */
  private boolean isWithinBounds(Bullet bullet) {
    return map.getBoundaries().contains(bullet.getX(), bullet.getY());
  }
}