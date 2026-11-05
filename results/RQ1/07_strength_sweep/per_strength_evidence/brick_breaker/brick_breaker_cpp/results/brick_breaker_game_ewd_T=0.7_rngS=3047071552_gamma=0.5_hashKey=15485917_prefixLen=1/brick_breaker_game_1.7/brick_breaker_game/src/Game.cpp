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
      score_() {}

std::string Game::run() {
  // Initialize game state
  ball_.setPosition(100, 100);
  ball_.setVelocity(2, 2);
  paddle_.setPosition(100, 200);
  brick_.destroy(); // Start with destroyed brick for testing

  // Simple game loop simulation
  for (int i = 0; i < 5; ++i) {
    // Move ball
    ball_.move();
    
    // Check for collision with paddle
    if (collision_.detect(ball_, paddle_)) {
      // Reverse ball's vertical velocity on paddle hit
      int current_dx = ball_.getX() - 100; // Simplified calculation
      int current_dy = ball_.getY() - 100;
      ball_.setVelocity(current_dx, -current_dy);
      
      // Update score
      score_.update(10);
    }
    
    // Check for collision with brick
    if (collision_.detect(ball_, brick_)) {
      // Destroy brick
      brick_.destroy();
      
      // Update score
      score_.update(50);
    }
    
    // Move paddle (simple AI - move towards ball)
    if (paddle_.getX() < ball_.getX()) {
      paddle_.moveRight();
    } else if (paddle_.getX() > ball_.getX()) {
      paddle_.moveLeft();
    }
  }

  return "Game completed successfully";
}