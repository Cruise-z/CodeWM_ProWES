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
  std::cout << "Starting Pong Game..." << std::endl;
  
  // Simple game loop for demonstration
  for (int i = 0; i < 5; ++i) {
    // Move ball
    ball_.move();
    
    // Move paddle
    paddle_.move();
    
    // Check collision between ball and paddle
    if (collision_.detect(ball_, paddle_)) {
      std::cout << "Ball hit paddle!" << std::endl;
    }
    
    // Check collision between ball and brick
    if (collision_.detect(ball_, brick_)) {
      std::cout << "Ball hit brick!" << std::endl;
      brick_.destroy();
      score_.update(10);
    }
    
    // Display current score
    std::cout << "Current score: " << score_.getPoints() << std::endl;
  }
  
  std::cout << "Game over!" << std::endl;
}