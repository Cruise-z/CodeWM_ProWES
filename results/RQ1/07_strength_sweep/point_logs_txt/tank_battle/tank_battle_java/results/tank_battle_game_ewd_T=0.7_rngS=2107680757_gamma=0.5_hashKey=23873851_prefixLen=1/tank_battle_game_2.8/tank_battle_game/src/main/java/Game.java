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
    // Move player tank
    player.move();
    
    // Move enemy tanks (simple AI)
    for (Tank enemy : enemies) {
      if (enemy != null) {
        enemy.move();
      }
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
    
    // Detect collisions
    collisionDetector.detectCollisions(player, enemies, bullets, map, scoreBoard);
    
    // Update score
    scoreBoard.updateScore();
  }

  /**
   * Renders the current game state.
   */
  private void render() {
    // In a real implementation, this would handle rendering to a display
    // For now, we'll just print some information
    System.out.println("Player position: (" + player.getX() + ", " + player.getY() + ")");
    System.out.println("Score: " + scoreBoard.getScore());
  }
}