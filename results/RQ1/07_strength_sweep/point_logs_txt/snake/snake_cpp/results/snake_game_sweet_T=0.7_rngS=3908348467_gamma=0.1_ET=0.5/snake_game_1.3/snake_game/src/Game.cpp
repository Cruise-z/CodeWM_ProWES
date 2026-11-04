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
    : snake_(Point(5, 5)),
      food_(10, 10),
      map_(10, 10),
      rules_() {
}

void Game::Run() {
  int32_t score = 0;
  bool game_over = false;
  
  while (!game_over) {
    // Draw the current state
    map_.Draw();
    snake_.Move(Direction::UP);  // Example movement, in real game this would be input-driven
    
    // Check for collisions
    game_over = rules_.CheckCollision(snake_, map_);
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate(snake_, map_.GetWidth(), map_.GetHeight());
      score++;
    }
    
    // Update game state
    game_over = !rules_.UpdateGameState(snake_, food_, map_, score);
    
    // Simple delay to control game speed (in a real implementation, this would be more sophisticated)
    // For now, just a placeholder
  }
  
  std::cout << "Game Over! Final Score: " << score << std::endl;
}