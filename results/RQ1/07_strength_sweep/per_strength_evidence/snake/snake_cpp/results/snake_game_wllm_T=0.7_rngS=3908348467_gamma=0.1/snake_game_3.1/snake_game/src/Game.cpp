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
    : snake_(),
      food_(),
      map_(),
      rules_() {
}

void Game::Run() {
  // Initialize game state
  food_.Generate(map_, snake_);
  
  while (rules_.CheckCollision(snake_, map_) == false) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the game state
    map_.Draw();
    snake_.Move(Direction::RIGHT);  // Default movement, in a real game this would be input-driven
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(map_, snake_);
      rules_.UpdateGameState(snake_, food_, map_);
    } else {
      rules_.UpdateGameState(snake_, food_, map_);
    }
    
    // Brief pause for visualization
    usleep(500000);  // 0.5 seconds
  }
  
  std::cout << "Game Over! Final Score: " << rules_.GetScore() << std::endl;
}