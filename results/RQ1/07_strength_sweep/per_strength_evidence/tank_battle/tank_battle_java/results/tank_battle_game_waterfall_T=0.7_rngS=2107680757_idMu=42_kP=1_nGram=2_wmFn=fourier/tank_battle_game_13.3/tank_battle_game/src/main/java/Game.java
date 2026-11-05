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
   * Default constructor initializes all game components.
   */
  public Game() {
    this.player = new Tank(100, 100);
    this.enemies = new Tank[]{new Tank(500, 100), new Tank(500, 500)};
    this.bullets = new Bullet[0];
    this.map = new Map();
    this.collisionDetector = new CollisionDetector();
    this.scoreBoard = new ScoreBoard();
  }

  /**
   * Main game loop that runs the simulation.
   */
  public void run() {
    // Simulate one game tick
    updateGame();
    
    // In a real implementation, this would run in a loop with a fixed time step
    // For this test scenario, we'll just run once
  }

  /**
   * Updates the state of all game elements.
   */
  private void updateGame() {
    // Move player tank
    player.move();

    // Move enemy tanks
    for (Tank enemy : enemies) {
      enemy.move();
    }

    // Move bullets
    Bullet[] updatedBullets = new Bullet[0];
    for (Bullet bullet : bullets) {
      bullet.move();
      
      // Only keep bullets that are still within map boundaries
      if (isWithinBoundaries(bullet)) {
        updatedBullets = Arrays.copyOf(updatedBullets, updatedBullets.length + 1);
        updatedBullets[updatedBullets.length - 1] = bullet;
      }
    }
    bullets = updatedBullets;

    // Detect collisions
    collisionDetector.detectCollisions(player, enemies, bullets);

    // Update score based on collisions
    scoreBoard.updateScore();
  }

  /**
   * Checks if a bullet is within the map boundaries.
   *
   * @param bullet The bullet to check
   * @return true if bullet is within boundaries, false otherwise
   */
  private boolean isWithinBoundaries(Bullet bullet) {
    return map.getBoundaries().contains(bullet.getX(), bullet.getY());
  }
}