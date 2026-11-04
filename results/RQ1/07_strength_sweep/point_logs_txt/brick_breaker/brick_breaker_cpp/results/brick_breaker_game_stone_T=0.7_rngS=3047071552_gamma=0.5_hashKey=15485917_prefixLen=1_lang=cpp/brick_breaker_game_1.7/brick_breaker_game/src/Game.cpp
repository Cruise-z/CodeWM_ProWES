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

Game::Game() {
  // Initialize game components
  // Ball starts at center with some initial velocity
  ball_.setPosition(400, 300);
  ball_.setVelocity(2, 2);
  
  // Paddle starts at bottom center
  paddle_.setPosition(350, 550);
  paddle_.setVelocity(5, 0);
  
  // Brick starts at top
  brick_.setPosition(200, 100);
  brick_.destroy(); // Start with brick destroyed to avoid conflicts with initial setup
}

void Game::run() {
  // Simple game loop
  // In a real implementation, this would contain game logic and rendering
  std::cout << "Starting Pong Game..." << std::endl;
  
  // Move ball and paddle
  ball_.move();
  paddle_.move();
  
  // Check for collisions
  if (collision_.detect(ball_, paddle_)) {
    // Handle collision with paddle
    // Reverse ball's vertical velocity
    int new_dx = ball_.getDx();
    int new_dy = -ball_.getDy();
    ball_.setVelocity(new_dx, new_dy);
    
    // Update score
    score_.update(10);
  }
  
  if (collision_.detect(ball_, brick_)) {
    // Handle collision with brick
    brick_.destroy();
    score_.update(50);
  }
  
  std::cout << "Current Score: " << score_.getValue() << std::endl;
}