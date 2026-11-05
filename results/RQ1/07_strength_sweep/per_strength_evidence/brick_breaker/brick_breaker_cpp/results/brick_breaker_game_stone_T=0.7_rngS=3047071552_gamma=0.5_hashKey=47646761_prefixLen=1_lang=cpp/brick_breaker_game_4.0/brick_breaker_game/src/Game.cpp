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

#include "Game.h"
#include <iostream>

Game::Game()
    : ball_(),
      paddle_(),
      brick_(),
      collision_(),
      score_() {
  // Initialize game components in the constructor
  // Set initial positions for ball, paddle, and brick
  ball_.setPosition(100, 100);
  ball_.setVelocity(2, 2);
  paddle_.setPosition(100, 200);
  brick_.setPosition(50, 50);
}

void Game::run() {
  // Main game loop
  std::cout << "Starting game..." << std::endl;
  
  // Simulate a few game ticks
  for (int i = 0; i < 5; ++i) {
    // Move ball
    ball_.move();
    
    // Move paddle
    paddle_.move();
    
    // Check collisions
    if (collision_.detect(ball_, paddle_)) {
      // Handle paddle collision
      ball_.setVelocity(-ball_.getDX(), ball_.getDY());
      std::cout << "Ball hit paddle!" << std::endl;
    }
    
    if (collision_.detect(ball_, brick_)) {
      // Handle brick collision
      brick_.destroy();
      score_.update(10);
      std::cout << "Ball hit brick! Score: " << score_.getScore() << std::endl;
    }
    
    // Check wall collisions
    if (collision_.detectWallCollision(ball_)) {
      // Reverse ball direction on wall collision
      ball_.setVelocity(-ball_.getDX(), -ball_.getDY());
      std::cout << "Ball hit wall!" << std::endl;
    }
    
    // Print game state
    std::cout << "Ball pos: (" << ball_.getX() << ", " << ball_.getY() << ")" << std::endl;
    std::cout << "Paddle pos: (" << paddle_.getX() << ", " << paddle_.getY() << ")" << std::endl;
    std::cout << "Brick destroyed: " << (brick_.isDestroyed() ? "Yes" : "No") << std::endl;
  }
  
  std::cout << "Game over! Final score: " << score_.getScore() << std::endl;
}