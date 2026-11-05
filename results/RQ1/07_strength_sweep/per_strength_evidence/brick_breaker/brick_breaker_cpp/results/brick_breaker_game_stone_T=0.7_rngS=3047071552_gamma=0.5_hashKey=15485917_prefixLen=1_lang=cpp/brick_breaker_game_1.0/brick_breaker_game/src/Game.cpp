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
  // with input handling, updating, rendering, etc.
  
  // Move ball and paddle
  ball_.move();
  paddle_.moveRight(); // Example movement
  
  // Check for collisions
  if (collision_.detect(ball_, paddle_)) {
    // Handle paddle collision
    // In a real game, this might reverse ball direction
  }
  
  if (collision_.detect(ball_, brick_)) {
    // Handle brick collision
    brick_.destroy();
    score_.update(10); // Award points for destroying brick
  }
  
  // Print current state for debugging
  std::cout << "Ball at (" << ball_.getX() << ", " << ball_.getY() << ")\n";
  std::cout << "Paddle at (" << paddle_.getX() << ", " << paddle_.getY() << ")\n";
  std::cout << "Brick alive: " << (brick_.isAlive() ? "yes" : "no") << "\n";
  std::cout << "Score: " << score_.getPoints() << "\n";
}