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
  // Initialize game components
  ball_.setPosition(400, 300);
  ball_.setVelocity(2, -2);
  paddle_.setPosition(350, 550);
  paddle_.setDirection(0);
  brick_.setPosition(200, 100);
  brick_.destroy();  // Start with brick destroyed for testing purposes
}

void Game::run() {
  // Simple game loop for demonstration
  for (int i = 0; i < 10; ++i) {
    ball_.move();
    paddle_.move();
    
    // Check for collisions
    if (collision_.detect(ball_, paddle_)) {
      // Reverse ball vertical direction on paddle hit
      int new_dx = ball_.getDX();
      int new_dy = -ball_.getDY();
      ball_.setVelocity(new_dx, new_dy);
    }
    
    if (collision_.detect(ball_, brick_)) {
      // Destroy brick and update score
      brick_.destroy();
      score_.update(10);
    }
    
    // Print current state for debugging
    std::cout << "Ball: (" << ball_.getX() << ", " << ball_.getY() << ")" << std::endl;
    std::cout << "Paddle: (" << paddle_.getX() << ", " << paddle_.getY() << ")" << std::endl;
    std::cout << "Brick destroyed: " << (brick_.isDestroyed() ? "Yes" : "No") << std::endl;
    std::cout << "Score: " << score_.getScore() << std::endl;
    std::cout << "---" << std::endl;
  }
}