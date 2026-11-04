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
 * Initializes all game components including the snake, food, map, and rules.
 */
Game::Game() {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles input, updates game state,
 * checks for collisions, and renders the game.
 */
void Game::run() {
  // In a full implementation, this would contain the main game loop
  // with input handling, state updates, and rendering
  // For this minimal implementation, we'll just demonstrate the orchestration
  
  std::cout << "Starting game loop..." << std::endl;
  
  // Example of how components might be used in the game loop
  snake_.move();
  food_.generate();
  map_.draw();
  
  // Check for collisions
  if (rules_.check_collision(snake_, map_)) {
    std::cout << "Collision detected! Game over." << std::endl;
    return;
  }
  
  // Check for food consumption
  if (rules_.check_food_consumption(snake_, food_)) {
    rules_.update_game_state(snake_, food_);
    std::cout << "Food consumed! Snake grew." << std::endl;
  }
  
  std::cout << "Game loop completed." << std::endl;
}