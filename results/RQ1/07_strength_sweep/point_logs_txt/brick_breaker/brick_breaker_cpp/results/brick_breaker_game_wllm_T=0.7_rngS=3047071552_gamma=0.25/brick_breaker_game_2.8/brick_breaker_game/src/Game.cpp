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

Game::Game() = default;

void Game::run() {
  // Initialize game objects
  ball_.reset();
  paddle_.reset();
  brick_.reset();
  
  // Simple game loop - in a real implementation this would be more complex
  // and handle input, rendering, etc.
  while (true) {
    // Move the ball
    ball_.move();
    
    // Check for collisions
    if (Collision::detectWallCollision(ball_)) {
      if (ball_.getY() <= ball_.getRadius() || 
          ball_.getY() >= 600 - ball_.getRadius()) {
        ball_.bounceY();
      }
      if (ball_.getX() <= ball_.getRadius() || 
          ball_.getX() >= 800 - ball_.getRadius()) {
        ball_.bounceX();
      }
    }
    
    if (Collision::detect(ball_, paddle_)) {
      ball_.bounceY();
      score_.update(10);
    }
    
    if (Collision::detect(ball_, brick_)) {
      brick_.destroy();
      ball_.bounceY();
      score_.update(50);
    }
    
    // Simple delay to control game speed
    // In a real implementation, this would be replaced with proper timing
    for (volatile int i = 0; i < 1000000; ++i) {}
  }
}