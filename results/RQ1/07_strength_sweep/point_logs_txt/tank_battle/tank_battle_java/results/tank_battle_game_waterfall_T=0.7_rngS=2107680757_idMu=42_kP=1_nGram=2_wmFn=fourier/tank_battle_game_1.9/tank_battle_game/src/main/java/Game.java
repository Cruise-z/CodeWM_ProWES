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
    this.player = new Tank(100, 100, 50, 50);
    this.enemies = new Tank[]{new Tank(200, 200, 50, 50), new Tank(300, 300, 50, 50)};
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

      // Fire bullets (simplified logic)
      Bullet playerBullet = player.fire();
      if (playerBullet != null) {
        bullets = addBullet(bullets, playerBullet);
      }

      // Move all bullets
      for (Bullet bullet : bullets) {
        bullet.move();
      }

      // Detect collisions
      collisionDetector.detectCollisions(bullets, enemies, player, map);

      // Update score
      scoreBoard.updateScore();
    }
  }

  /**
   * Adds a bullet to the array of bullets.
   *
   * @param existingBullets The current array of bullets
   * @param newBullet       The new bullet to add
   * @return A new array containing all bullets including the new one
   */
  private Bullet[] addBullet(Bullet[] existingBullets, Bullet newBullet) {
    Bullet[] newBullets = new Bullet[existingBullets.length + 1];
    System.arraycopy(existingBullets, 0, newBullets, 0, existingBullets.length);
    newBullets[existingBullets.length] = newBullet;
    return newBullets;
  }
}