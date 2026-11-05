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
    : snake_(std::vector<int32_t>{10, 10}),
      food_(std::vector<int32_t>{15, 15}),
      map_(20, 20),
      rules_() {}

void Game::Run() {
  int32_t score = 0;
  bool game_running = true;
  
  while (game_running) {
    // Draw the game state
    map_.Draw();
    snake_.Move(Direction::RIGHT);  // Example movement, in real game this would be input-driven
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      game_running = false;
      std::cout << "Game Over! Snake collided.\n";
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      score += 10;
      
      // Generate new food
      food_.Generate(map_.GetWidth(), map_.GetHeight());
    }
    
    // Update game state
    game_running = rules_.UpdateGameState(snake_, food_, map_, score);
    
    // Simple delay for demonstration purposes
    // In a real implementation, this would be replaced with proper game timing
    std::cout << "Score: " << score << "\n";
  }
}