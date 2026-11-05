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
 * Game orchestrates the main game loop and manages all game entities.
 */
public class Game {
  // Game entities
  private Tank player;
  private Tank[] enemies;
  private Bullet[] bullets;
  private Map map;
  private CollisionDetector collisionDetector;
  private ScoreBoard scoreBoard;

  // Game state
  private boolean isRunning;

  /**
   * Constructor initializes game components.
   */
  public Game() {
    this.player = new Tank(100, 100);
    this.enemies = new Tank[3];
    this.enemies[0] = new Tank(500, 100);
    this.enemies[1] = new Tank(500, 300);
    this.enemies[2] = new Tank(500, 500);
    this.bullets = new Bullet[0];  // Start with empty bullet array
    this.map = new Map();
    this.collisionDetector = new CollisionDetector();
    this.scoreBoard = new ScoreBoard();
    this.isRunning = false;
  }

  /**
   * Runs the main game loop.
   */
  public void run() {
    isRunning = true;
    
    // Game loop
    while (isRunning) {
      update();
      render();
      
      try {
        Thread.sleep(100); // Control game speed
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        break;
      }
    }
  }

  /**
   * Updates the game state.
   */
  private void update() {
    // Move player
    player.move();
    
    // Move enemies
    for (Tank enemy : enemies) {
      if (enemy != null) {
        enemy.move();
      }
    }
    
    // Fire bullets (player fires once per frame)
    Bullet newBullet = player.fire();
    if (newBullet != null) {
      bullets = addBullet(bullets, newBullet);
    }
    
    // Move bullets
    moveBullets();
    
    // Detect collisions
    List<Object> collisions = collisionDetector.detectCollisions(player, enemies, bullets, map);
    
    // Update score based on collisions
    scoreBoard.updateScore(collisions);
    
    // Handle bullet removal after collision
    removeBullets(collisions);
  }

  /**
   * Moves all bullets in the game.
   */
  private void moveBullets() {
    for (int i = 0; i < bullets.length; i++) {
      if (bullets[i] != null) {
        bullets[i].move();
      }
    }
  }

  /**
   * Adds a new bullet to the bullets array.
   *
   * @param existingBullets the current array of bullets
   * @param newBullet       the new bullet to add
   * @return a new array containing all bullets including the new one
   */
  private Bullet[] addBullet(Bullet[] existingBullets, Bullet newBullet) {
    Bullet[] newBullets = new Bullet[existingBullets.length + 1];
    System.arraycopy(existingBullets, 0, newBullets, 0, existingBullets.length);
    newBullets[existingBullets.length] = newBullet;
    return newBullets;
  }

  /**
   * Removes bullets that have collided.
   *
   * @param collisions list of collision events
   */
  private void removeBullets(List<Object> collisions) {
    // In a more complex implementation, this would filter out bullets involved in collisions
    // For now, we'll assume all bullets that go off-screen or hit something are removed
    List<Bullet> validBullets = new ArrayList<>();
    for (Bullet bullet : bullets) {
      if (bullet != null) {
        // Simple check: if bullet is within map boundaries, keep it
        // This is a simplified version - in practice, you'd check if it hit anything
        if (map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
          validBullets.add(bullet);
        }
      }
    }
    bullets = validBullets.toArray(new Bullet[0]);
  }

  /**
   * Renders the current game state.
   */
  private void render() {
    // In a real implementation, this would handle rendering to a display
    // For now, just print some basic info
    System.out.println("Player position: (" + player.getX() + ", " + player.getY() + ")");
    System.out.println("Number of bullets: " + bullets.length);
  }
}