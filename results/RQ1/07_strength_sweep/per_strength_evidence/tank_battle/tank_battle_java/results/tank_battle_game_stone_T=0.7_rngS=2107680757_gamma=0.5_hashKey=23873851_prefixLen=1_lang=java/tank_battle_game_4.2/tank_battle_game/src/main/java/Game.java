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
      
      // For demo purposes, we'll break after a few iterations
      // In a real implementation, this would continue until game over condition
      break;
    }
  }

  /**
   * Initializes the game state.
   */
  private void initializeGameState() {
    // Nothing needed for this simple implementation
  }

  /**
   * Updates the game state.
   */
  private void updateGameState() {
    // Move player tank
    player.move();

    // Move enemy tanks
    for (Tank enemy : enemies) {
      enemy.move();
    }

    // Move bullets
    List<Bullet> activeBullets = new ArrayList<>();
    for (Bullet bullet : bullets) {
      if (bullet != null) {
        bullet.move();
        // Only keep bullets that are still within bounds
        if (map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
          activeBullets.add(bullet);
        }
      }
    }
    bullets = activeBullets.toArray(new Bullet[0]);

    // Player fires
    Bullet playerBullet = player.fire();
    if (playerBullet != null) {
      Bullet[] newBullets = new Bullet[bullets.length + 1];
      System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
      newBullets[bullets.length] = playerBullet;
      bullets = newBullets;
    }

    // Enemies fire (simple logic for demo)
    for (Tank enemy : enemies) {
      Bullet enemyBullet = enemy.fire();
      if (enemyBullet != null) {
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        newBullets[bullets.length] = enemyBullet;
        bullets = newBullets;
      }
    }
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