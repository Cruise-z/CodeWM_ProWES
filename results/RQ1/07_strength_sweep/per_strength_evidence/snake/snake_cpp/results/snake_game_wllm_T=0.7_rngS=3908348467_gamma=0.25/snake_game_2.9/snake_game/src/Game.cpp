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
    : snake_(Position(5, 5)),
      food_(10, 10),
      map_(10, 10),
      rules_() {
  // Initialize food position
  food_.Generate(snake_);
}

void Game::Run() {
  // Simple game loop for demonstration
  // In a real implementation, this would handle input, update, and render cycles
  std::cout << "Starting game...\n";
  
  // For now, just show initial state
  map_.Draw();
  std::cout << "Snake length: " << snake_.GetLength() << "\n";
  std::cout << "Food position: (" << food_.GetPosition().x << ", " 
            << food_.GetPosition().y << ")\n";
  
  // Simple test of game mechanics
  snake_.Move(Direction::UP);
  std::cout << "Moved snake up\n";
  
  // Check if food was consumed
  if (rules_.CheckFoodConsumption(snake_, food_)) {
    snake_.Grow();
    food_.Consume();
    std::cout << "Food consumed! Snake grew.\n";
    
    // Generate new food
    food_.Generate(snake_);
  }
  
  std::cout << "Final snake length: " << snake_.GetLength() << "\n";
  std::cout << "Game ended.\n";
}