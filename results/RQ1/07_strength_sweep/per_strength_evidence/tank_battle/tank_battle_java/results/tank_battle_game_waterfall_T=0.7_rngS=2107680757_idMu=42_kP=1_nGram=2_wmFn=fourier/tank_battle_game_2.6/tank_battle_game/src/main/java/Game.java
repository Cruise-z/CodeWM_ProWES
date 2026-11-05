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
    this.player = new Tank(100, 100, 50);
    this.enemies = new Tank[]{new Tank(200, 200, 50), new Tank(300, 300, 50)};
    this.bullets = new Bullet[0]; // Start with no bullets
    this.collisionDetector = new CollisionDetector();
    this.scoreBoard = new ScoreBoard();
  }

  /**
   * Runs the main game loop.
   */
  public void run() {
    // In a real implementation, this would contain the main game loop
    // with update, render, and input handling logic
    
    // For now, we'll just demonstrate basic functionality
    player.move();
    player.fire();
    
    // Process enemies
    for (Tank enemy : enemies) {
      enemy.move();
    }
    
    // Update bullets
    Bullet[] newBullets = new Bullet[bullets.length];
    int index = 0;
    for (Bullet bullet : bullets) {
      bullet.move();
      // Only keep bullets that are still within bounds
      if (map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
        newBullets[index++] = bullet;
      }
    }
    
    // Resize array to actual number of live bullets
    Bullet[] finalBullets = new Bullet[index];
    System.arraycopy(newBullets, 0, finalBullets, 0, index);
    bullets = finalBullets;
    
    // Detect collisions
    collisionDetector.detectCollisions(player, enemies, bullets);
    
    // Update score based on collisions
    scoreBoard.updateScore();
  }
}