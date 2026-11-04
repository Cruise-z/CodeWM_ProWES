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

import java.util.ArrayList;
import java.util.List;

/**
 * Game class orchestrates the game flow and manages game entities.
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
    this.enemies = new Tank[]{new Tank(500, 500), new Tank(600, 600)};
    this.bullets = new Bullet[0]; // Start with empty bullet array
    this.collisionDetector = new CollisionDetector();
    this.scoreBoard = new ScoreBoard();
  }

  /**
   * Runs the main game loop.
   */
  public void run() {
    // Initialize game state
    initializeGameState();

    // Game loop
    while (true) {
      updateGameState();
      checkCollisions();
      updateScore();
      
      // Simple delay to control game speed (in a real implementation, this would be more sophisticated)
      try {
        Thread.sleep(100);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        break;
      }
    }
  }

  /**
   * Initializes the game state.
   */
  private void initializeGameState() {
    // In a more complex game, this might load levels, set initial positions, etc.
  }

  /**
   * Updates the game state including tank movements and bullet updates.
   */
  private void updateGameState() {
    // Move player tank
    player.move();

    // Move enemy tanks
    for (Tank enemy : enemies) {
      enemy.move();
    }

    // Move all bullets
    List<Bullet> activeBullets = new ArrayList<>();
    for (Bullet bullet : bullets) {
      if (bullet != null) {
        bullet.move();
        // Only keep bullets that are still within bounds
        if (map.isWithinBounds(bullet.getX(), bullet.getY())) {
          activeBullets.add(bullet);
        }
      }
    }
    bullets = activeBullets.toArray(new Bullet[0]);
  }

  /**
   * Checks for collisions between game entities.
   */
  private void checkCollisions() {
    collisionDetector.detectCollisions(player, enemies, bullets, map);
  }

  /**
   * Updates the score based on game events.
   */
  private void updateScore() {
    scoreBoard.updateScore();
  }
}