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

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components with default values.
 */
Game::Game()
    : snake_(Snake({10, 10})),
      food_(Food({5, 5})),
      map_(Map(20, 20)),
      rules_(Rules(map_)) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution, including
 * updating game state, handling user input, and rendering
 * the game screen.
 */
void Game::Run() {
  // In a full implementation, this would contain the main game loop
  // with input handling, state updates, and rendering calls.
  // For this simplified version, we'll just demonstrate the basic flow.
  
  std::cout << "Starting game..." << std::endl;
  
  // Example of using components
  snake_.Move();
  std::cout << "Snake moved. Head position: (" 
            << snake_.GetHeadPosition().first << ", " 
            << snake_.GetHeadPosition().second << ")" << std::endl;
  
  // Check for food consumption
  if (rules_.CheckFoodConsumption(snake_, food_)) {
    snake_.Grow();
    std::cout << "Food consumed! Snake grew to length: " 
              << snake_.GetLength() << std::endl;
    
    // Regenerate food at a new position
    food_.Generate({15, 15});
  }
  
  // Check for collisions
  if (rules_.CheckCollision(snake_)) {
    std::cout << "Collision detected! Game over." << std::endl;
    return;
  }
  
  // Draw the map
  map_.Draw();
  
  std::cout << "Game ended." << std::endl;
}