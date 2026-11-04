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
  paddle_.setPosition(100, 200);
  brick_.destroy();  // Start with a destroyed brick for testing
  
  // Simple game loop simulation
  std::cout << "Starting game loop..." << std::endl;
  
  // Move ball and paddle
  ball_.move();
  paddle_.move();
  
  // Check for collision
  if (collision_.detect(ball_, paddle_)) {
    std::cout << "Collision detected!" << std::endl;
    score_.update(10);
  }
  
  // Check brick status
  if (!brick_.isAlive()) {
    std::cout << "Brick is destroyed." << std::endl;
  }
  
  // Display current score
  std::cout << "Current score: " << score_.getValue() << std::endl;
  
  return "Game finished successfully";
}