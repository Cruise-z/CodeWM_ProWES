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
    : ball_(100.0f, 100.0f, 2.0f, 2.0f),
      paddle_(100.0f, 300.0f),
      brick_(100.0f, 100.0f),
      collision_(),
      score_() {}

void Game::run() {
  // Simple game loop for demonstration
  // In a real implementation, this would contain proper game loop logic
  // with input handling, rendering, and timing
  
  std::cout << "Starting Pong Game..." << std::endl;
  
  // Example of using components
  ball_.move();
  paddle_.moveRight();
  
  // Check for collisions
  if (collision_.detect(ball_, paddle_)) {
    // Handle paddle collision
    std::cout << "Ball hit paddle!" << std::endl;
  }
  
  if (collision_.detect(ball_, brick_)) {
    // Handle brick collision
    brick_.destroy();
    score_.update(10);
    std::cout << "Brick destroyed! Score: " << score_.getScore() << std::endl;
  }
  
  std::cout << "Game ended." << std::endl;
}