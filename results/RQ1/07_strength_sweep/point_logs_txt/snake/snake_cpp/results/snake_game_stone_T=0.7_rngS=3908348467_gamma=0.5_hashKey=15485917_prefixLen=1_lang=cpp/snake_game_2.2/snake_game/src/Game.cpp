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
    : snake_(Point(10, 10)),
      food_(Point(20, 20)),
      map_(20, 20),
      rules_() {}

void Game::Run() {
  bool game_over = false;
  
  while (!game_over) {
    // Draw the current state of the game
    map_.Draw();
    
    // Move the snake
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      game_over = true;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(snake_, Point(map_.GetWidth(), map_.GetHeight()));
    }
    
    // Update game state
    if (!rules_.UpdateGameState(snake_, food_, map_, game_over)) {
      break;
    }
    
    // Small delay to control game speed (can be removed for headless testing)
    #ifdef _WIN32
    Sleep(100);
    #else
    usleep(100000);  // 100ms delay
    #endif
  }
  
  std::cout << "Game Over!" << std::endl;
}