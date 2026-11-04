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

void Game::run() {
  // Simple game loop for demonstration
  // In a real implementation, this would contain proper game loop logic
  // with input handling, updates, and rendering
  
  // Move the ball
  ball_.move();
  
  // Move the paddle
  paddle_.move(10.0f);  // Move right by 10 units
  
  // Check for collisions
  if (collision_.detect(ball_, paddle_)) {
    // Handle paddle collision - reverse vertical direction
    float current_dx = ball_.getVelocityX();
    float current_dy = ball_.getVelocityY();
    ball_.setVelocity(current_dx, -current_dy);
  }
  
  if (collision_.detect(ball_, brick_)) {
    // Handle brick collision - destroy brick and update score
    brick_.destroy();
    score_.update(10);
  }
  
  // Print current game state for debugging
  std::cout << "Ball Position: (" << ball_.getPositionX() << ", " 
            << ball_.getPositionY() << ")" << std::endl;
  std::cout << "Paddle Position: (" << paddle_.getPositionX() << ", " 
            << paddle_.getPositionY() << ")" << std::endl;
  std::cout << "Brick Destroyed: " << (brick_.isDestroyed() ? "Yes" : "No") << std::endl;
  std::cout << "Score: " << score_.getScore() << std::endl;
}