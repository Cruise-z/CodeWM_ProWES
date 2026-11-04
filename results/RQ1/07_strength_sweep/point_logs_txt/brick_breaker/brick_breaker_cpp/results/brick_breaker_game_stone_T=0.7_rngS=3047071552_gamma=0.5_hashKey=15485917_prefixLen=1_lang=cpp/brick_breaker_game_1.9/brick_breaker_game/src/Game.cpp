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
}

void Game::run() {
  // Main game loop
  std::cout << "Starting Pong Game..." << std::endl;
  
  // In a real implementation, this would contain the game loop logic
  // that orchestrates ball movement, paddle control, collision detection,
  // brick destruction, and score updates.
  
  // For this simplified version, we'll just simulate a basic interaction
  // to demonstrate the orchestration
  
  // Move ball
  ball_.move();
  
  // Move paddle
  paddle_.move();
  
  // Check collision
  if (collision_.detect(ball_, paddle_)) {
    // Handle collision (simplified)
    std::cout << "Ball hit paddle!" << std::endl;
  }
  
  // Check if ball hits brick
  if (collision_.detect(ball_, brick_)) {
    // Destroy brick
    brick_.destroy();
    // Update score
    score_.update(10);
    std::cout << "Brick destroyed! Score: " << score_.getValue() << std::endl;
  }
  
  std::cout << "Game ended." << std::endl;
}