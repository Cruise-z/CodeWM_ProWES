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

/// @file src/Game.cpp
/// @brief Implementation of the Game orchestration class.

#include "Game.h"
#include <iostream>

/// @brief Constructs a new Game object.
Game::Game() = default;

/// @brief Destroys the Game object.
Game::~Game() = default;

/// @brief Runs the main game loop.
/// @return Exit status of the game.
int Game::run() {
  // Initialize game components
  ball_.setPosition(400, 300);
  ball_.setVelocity(3, 3);
  paddle_.setPosition(400, 550);
  paddle_.setVelocity(5);
  brick_.setPosition(400, 100);
  
  // Simple game loop
  for (int i = 0; i < 100; ++i) {
    // Move ball and paddle
    ball_.move();
    paddle_.move();
    
    // Check for collisions
    if (collision_.detect(ball_, paddle_)) {
      // Reverse ball's vertical velocity on paddle hit
      float new_dy = -ball_.getDy();
      ball_.setVelocity(ball_.getDx(), new_dy);
    }
    
    if (collision_.detect(ball_, brick_)) {
      // Destroy brick and update score
      brick_.destroy();
      score_.update(10);
    }
    
    // Simple boundary checking for ball
    if (ball_.getX() <= 0 || ball_.getX() >= 800) {
      float new_dx = -ball_.getDx();
      ball_.setVelocity(new_dx, ball_.getDy());
    }
    
    if (ball_.getY() <= 0) {
      float new_dy = -ball_.getDy();
      ball_.setVelocity(ball_.getDx(), new_dy);
    }
    
    // Check if ball went below paddle (game over condition)
    if (ball_.getY() > 600) {
      std::cout << "Game Over! Final Score: " << score_.getScore() << std::endl;
      break;
    }
  }
  
  std::cout << "Game finished. Final Score: " << score_.getScore() << std::endl;
  return 0;
}