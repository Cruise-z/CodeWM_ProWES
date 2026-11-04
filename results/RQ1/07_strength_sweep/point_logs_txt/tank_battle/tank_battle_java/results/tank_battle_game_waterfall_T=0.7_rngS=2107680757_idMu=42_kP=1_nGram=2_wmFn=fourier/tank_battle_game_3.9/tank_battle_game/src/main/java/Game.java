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
    this.player = new Tank(100, 100);
    this.enemies = new Tank[]{new Tank(200, 200), new Tank(300, 300)};
    this.bullets = new Bullet[0]; // Start with no bullets
    this.map = new Map();
    this.collisionDetector = new CollisionDetector();
    this.scoreBoard = new ScoreBoard();
  }

  /**
   * Runs the main game loop.
   */
  public void run() {
    // In a real implementation, this would contain the game loop
    // For now, we'll just demonstrate basic functionality
    player.move();
    Bullet bullet = player.fire();
    if (bullet != null) {
      // Add bullet to array (simplified)
      Bullet[] newBullets = new Bullet[bullets.length + 1];
      System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
      newBullets[bullets.length] = bullet;
      bullets = newBullets;
    }
    
    // Move all bullets
    for (Bullet b : bullets) {
      if (b != null) {
        b.move();
      }
    }
    
    // Detect collisions
    collisionDetector.detectCollisions(player, enemies, bullets, map);
    
    // Update score
    scoreBoard.updateScore();
  }
}