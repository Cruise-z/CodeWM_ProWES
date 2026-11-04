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
  ball_.setVelocity(2.0f, -2.0f);
  paddle_.setPosition(350, 550);
  brick_.setPosition(300, 100);
  
  // Simple game loop for demonstration
  // In a real implementation, this would be more complex
  // and handle input, rendering, etc.
  for (int i = 0; i < 10; ++i) {
    // Move ball
    ball_.move();
    
    // Move paddle (simple AI for demo)
    if (ball_.getX() > paddle_.getX()) {
      paddle_.move(1);  // Move right
    } else {
      paddle_.move(-1); // Move left
    }
    
    // Check collisions
    if (collision_.detect(ball_, paddle_)) {
      // Reverse ball's vertical direction
      ball_.setVelocity(ball_.getDx(), -ball_.getDy());
      score_.update(10);
    }
    
    if (collision_.detect(ball_, brick_)) {
      brick_.destroy();
      score_.update(50);
    }
    
    // Print current score for demo
    std::cout << "Score: " << score_.getPoints() << std::endl;
  }
  
  return 0;
}