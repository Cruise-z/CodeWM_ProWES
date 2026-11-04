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
  // Simple game loop for demonstration
  // In a real implementation, this would contain the main game logic
  // including input handling, updating game state, and rendering
  
  std::cout << "Starting Pong Game..." << std::endl;
  
  // Move ball and paddle to demonstrate basic functionality
  ball_.move();
  paddle_.moveRight();
  
  // Check for collisions
  if (collision_.detect(ball_, paddle_)) {
    std::cout << "Ball hit paddle!" << std::endl;
  }
  
  // Create a brick and check collision
  Brick test_brick;
  if (collision_.detect(ball_, test_brick)) {
    std::cout << "Ball hit brick!" << std::endl;
    test_brick.destroy();
    score_.update(10);
  }
  
  std::cout << "Current score: " << score_.getScore() << std::endl;
  std::cout << "Game ended." << std::endl;
}