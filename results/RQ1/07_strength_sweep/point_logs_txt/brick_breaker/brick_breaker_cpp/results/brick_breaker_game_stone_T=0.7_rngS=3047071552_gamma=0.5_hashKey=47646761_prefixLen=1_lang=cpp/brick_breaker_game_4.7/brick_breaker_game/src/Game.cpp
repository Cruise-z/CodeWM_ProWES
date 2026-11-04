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
  std::cout << "Starting Pong Game..." << std::endl;
  
  // Simple game loop for demonstration
  // In a real implementation, this would contain more complex game logic
  // and potentially a windowing system for rendering
  
  // Example of using the components
  ball_.move();
  paddle_.move(10);
  
  // Check for collisions
  if (collision_.detect(ball_, paddle_)) {
    std::cout << "Ball hit paddle!" << std::endl;
  }
  
  if (collision_.detect(ball_, brick_)) {
    std::cout << "Ball hit brick!" << std::endl;
    brick_.destroy();
    score_.update(10);
  }
  
  std::cout << "Current score: " << score_.getScore() << std::endl;
  
  return 0;
}