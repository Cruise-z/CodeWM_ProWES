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
/// @brief Implementation file for the Game class that orchestrates the Pong game.

#include "Game.h"
#include <iostream>

/// @brief Constructs a new Game object.
Game::Game() {}

/// @brief Runs the main game loop.
/// @return A string indicating the result of the game run.
std::string Game::run() {
  // Initialize game objects
  ball_.setPosition(400, 300);
  paddle_.setPosition(350, 550);
  brick_.setPosition(360, 100);
  
  // Simple game loop for demonstration
  // In a real implementation, this would contain more complex game logic
  // and would likely involve input handling, rendering, etc.
  
  // Move ball and paddle
  ball_.move();
  paddle_.moveRight();
  
  // Check for collisions
  if (collision_.detect(ball_, paddle_)) {
    // Handle collision with paddle
    score_.update(10);
  }
  
  if (collision_.detect(ball_, brick_)) {
    // Handle collision with brick
    brick_.destroy();
    score_.update(50);
  }
  
  // Return success message
  return "Game ran successfully";
}