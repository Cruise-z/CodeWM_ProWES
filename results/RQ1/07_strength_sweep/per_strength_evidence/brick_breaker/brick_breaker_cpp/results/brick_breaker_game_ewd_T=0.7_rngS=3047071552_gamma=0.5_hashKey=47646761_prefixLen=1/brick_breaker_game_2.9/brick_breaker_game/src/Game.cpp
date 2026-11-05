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
    : ball_(100, 100, 5, 5, 5),
      paddle_(100, 150, 100, 20),
      brick_(100, 100, 50, 20),
      collision_(),
      score_(0) {}

void Game::run() {
  // Simple game loop for demonstration
  // In a real implementation, this would contain more complex game logic
  std::cout << "Starting game..." << std::endl;
  
  // Move ball and paddle
  ball_.move();
  paddle_.move(10);
  
  // Detect collisions
  if (collision_.detect(ball_, paddle_)) {
    std::cout << "Ball hit paddle!" << std::endl;
  }
  
  // Destroy brick if hit
  if (collision_.detect(ball_, brick_)) {
    brick_.destroy();
    score_.update(10);
    std::cout << "Brick destroyed! Score: " << score_.get_points() << std::endl;
  }
  
  std::cout << "Game ended." << std::endl;
}