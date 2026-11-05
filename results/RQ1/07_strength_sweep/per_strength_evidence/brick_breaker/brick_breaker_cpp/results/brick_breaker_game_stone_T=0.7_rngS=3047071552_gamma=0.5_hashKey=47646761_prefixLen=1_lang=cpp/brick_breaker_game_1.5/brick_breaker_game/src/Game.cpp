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
}

int Game::run() {
  // Initialize game objects
  ball_.setPosition(100, 100);
  paddle_.setPosition(100, 200);
  brick_.setPosition(50, 50);
  
  // Simple game loop
  for (int i = 0; i < 10; ++i) {
    // Move ball
    ball_.move();
    
    // Check collision with paddle
    if (collision_.detect(ball_, paddle_)) {
      // Handle paddle collision
      std::cout << "Ball hit paddle!" << std::endl;
    }
    
    // Check collision with brick
    if (collision_.detect(ball_, brick_)) {
      // Handle brick collision
      brick_.destroy();
      score_.update(10);
      std::cout << "Ball hit brick! Score: " << score_.getScore() << std::endl;
    }
    
    // Check if brick is destroyed
    if (!brick_.isAlive()) {
      std::cout << "Brick destroyed!" << std::endl;
      break;
    }
  }
  
  return 0;
}