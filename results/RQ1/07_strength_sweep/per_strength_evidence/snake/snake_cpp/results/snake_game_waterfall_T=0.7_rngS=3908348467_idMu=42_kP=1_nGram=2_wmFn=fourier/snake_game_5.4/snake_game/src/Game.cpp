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

Game::Game() : is_running_(false) {}

void Game::Run() {
  is_running_ = true;
  
  // Initialize game components
  food_.Generate(map_);
  
  while (is_running_) {
    // In a real implementation, this would handle input, update game state,
    // render the display, and manage timing.
    
    // For this basic implementation, we'll just demonstrate the flow
    std::cout << "Game running..." << std::endl;
    
    // Simple demonstration of rule checking
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate(map_);
    }
    
    if (rules_.CheckCollision(snake_, map_)) {
      is_running_ = false;
      std::cout << "Game Over! Collision detected." << std::endl;
    }
    
    // Break the loop for demo purposes
    is_running_ = false;
  }
}