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
  ball_.setPosition(400, 300);
  ball_.setVelocity(2, 2);
  paddle_.setPosition(360, 550);
  brick_.setPosition(300, 100);
  
  // Simple game loop for demonstration
  for (int i = 0; i < 10; ++i) {
    // Move ball
    ball_.move();
    
    // Check collision with paddle
    if (collision_.detect(ball_, paddle_)) {
      // Reverse ball's vertical velocity on paddle hit
      auto velocity = ball_.getVelocity();
      ball_.setVelocity(velocity.first, -velocity.second);
      score_.update(10);
    }
    
    // Check collision with brick
    if (collision_.detect(ball_, brick_)) {
      brick_.destroy();
      score_.update(50);
    }
    
    // Move paddle (simple AI - follow ball horizontally)
    auto ball_pos = ball_.getPosition();
    auto paddle_pos = paddle_.getPosition();
    
    if (ball_pos.first < paddle_pos.first) {
      paddle_.moveLeft();
    } else if (ball_pos.first > paddle_pos.first) {
      paddle_.moveRight();
    }
    
    // Check if ball went below paddle (game over condition)
    if (ball_pos.second > 600) {
      return "Game Over";
    }
  }
  
  return "Game Completed";
}