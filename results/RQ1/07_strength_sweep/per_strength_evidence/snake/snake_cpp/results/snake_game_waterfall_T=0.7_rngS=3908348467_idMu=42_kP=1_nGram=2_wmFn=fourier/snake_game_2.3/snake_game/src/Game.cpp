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
 * @brief Construct a new Game object.
 *
 * Initializes the game components with default settings.
 */
Game::Game() : snake_(), food_(), map_(), rules_() {}

/**
 * @brief Run the main game loop.
 *
 * Executes the game loop which includes updating game state,
 * checking for collisions, and rendering the game.
 */
void Game::Run() {
  // In a real implementation, this would contain the main game loop
  // For now, we'll just demonstrate the orchestration works
  std::cout << "Starting Snake Game..." << std::endl;
  
  // Demonstrate component usage
  snake_.Move();
  food_.Generate(map_.GetWidth() - 1, map_.GetHeight() - 1);
  
  // Check for collisions
  if (rules_.CheckCollision(snake_, map_)) {
    std::cout << "Game Over: Collision detected!" << std::endl;
    return;
  }
  
  // Check for food consumption
  if (rules_.CheckFoodConsumption(snake_, food_)) {
    snake_.Grow();
    food_.Consume();
    std::cout << "Food consumed! Snake grew." << std::endl;
  }
  
  // Update game state
  rules_.UpdateGameState(snake_, food_, map_);
  
  // Draw the map
  map_.Draw();
  
  std::cout << "Game loop completed." << std::endl;
}