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

Game::Game() {}

std::string Game::run() {
  // Initialize game components
  ball_.setPosition(100, 100);
  ball_.setVelocity(2, 2);
  paddle_.setPosition(100, 200);
  brick_.setPosition(100, 50);
  
  // Simple game loop simulation
  for (int i = 0; i < 10; ++i) {
    // Move ball
    ball_.move();
    
    // Check collision with paddle
    if (collision_.detect(ball_, paddle_)) {
      // Reverse ball's vertical velocity on collision with paddle
      auto velocity = ball_.getVelocity();
      ball_.setVelocity(velocity.first, -velocity.second);
      score_.update(10);
    }
    
    // Check collision with brick
    if (collision_.detect(ball_, brick_)) {
      brick_.destroy();
      score_.update(50);
    }
  }
  
  return "Game completed successfully";
}