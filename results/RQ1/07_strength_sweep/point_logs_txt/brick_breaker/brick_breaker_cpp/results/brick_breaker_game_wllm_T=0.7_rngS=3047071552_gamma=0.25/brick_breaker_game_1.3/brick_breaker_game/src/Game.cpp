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

int Game::run() {
  // Simple game loop for demonstration
  // In a real implementation, this would contain proper game logic
  // and interaction between entities
  
  // Move the ball
  ball_.move();
  
  // Move the paddle
  paddle_.move(5); // Move right by 5 units
  
  // Check for collision between ball and paddle
  if (collision_.detect(ball_, paddle_)) {
    // Handle collision (simple bounce)
    auto velocity = ball_.getVelocity();
    ball_.setVelocity(-velocity.first, velocity.second);
    
    // Update score
    score_.update(10);
  }
  
  // Check for collision between ball and brick
  if (collision_.detect(ball_, brick_)) {
    // Destroy brick
    brick_.destroy();
    
    // Update score
    score_.update(50);
  }
  
  // Print current score for demonstration
  std::cout << "Current Score: " << score_.getValue() << std::endl;
  
  return 0;
}