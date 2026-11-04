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
  // Initialize game components with default values
  ball_.setPosition(400, 300);
  ball_.setVelocity(2, -2);
  paddle_.setPosition(370, 550);
  brick_.setPosition(200, 100);
}

std::string Game::run() {
  // Simple game loop for demonstration
  // In a real implementation, this would contain more complex game logic
  // and potentially a windowing system
  
  // Move the ball
  ball_.move();
  
  // Check for collisions
  if (collision_.detect(ball_, paddle_)) {
    // Reverse ball's vertical direction on paddle hit
    auto velocity = ball_.getVelocity();
    ball_.setVelocity(velocity.first, -velocity.second);
  }
  
  // Check collision with brick
  if (collision_.detect(ball_, brick_)) {
    // Destroy brick and update score
    brick_.destroy();
    score_.update(brick_);
  }
  
  // Move paddle (in a real game this would be controlled by input)
  paddle_.moveRight();
  
  // Return game result (simplified for this example)
  return "Game running";
}