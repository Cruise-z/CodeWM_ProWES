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
      food_(snake_),
      map_(),
      rules_() {}

void Game::Run() {
  GameState current_state = GameState::kPlaying;
  
  while (current_state == GameState::kPlaying) {
    // Move the snake
    snake_.Move(Direction::kRight);  // Default movement, would be controlled by input in a real game
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate(snake_);
    }
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      current_state = GameState::kGameOver;
    }
    
    // Update game state
    current_state = rules_.UpdateGameState(snake_, food_, map_, current_state);
    
    // Draw the game state
    map_.Draw();
    
    // Small delay to make the game visible (would be replaced with proper game loop timing)
    // In a real implementation, this would be replaced with a proper game loop timing mechanism
    std::cout << "Snake length: " << snake_.GetLength() << std::endl;
    std::cout << "Food position: (" << food_.GetPosition().x << ", " << food_.GetPosition().y << ")" << std::endl;
    std::cout << "Snake position: (" << snake_.GetPosition().x << ", " << snake_.GetPosition().y << ")" << std::endl;
    std::cout << "---" << std::endl;
  }
  
  std::cout << "Game Over!" << std::endl;
}