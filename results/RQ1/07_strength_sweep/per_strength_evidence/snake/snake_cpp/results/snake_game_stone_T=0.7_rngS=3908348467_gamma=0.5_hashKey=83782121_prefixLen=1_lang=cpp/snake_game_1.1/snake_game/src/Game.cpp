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
Game::Game()
    : snake_(), food_(), map_(), rules_() {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game flow by updating game state,
 * checking for collisions, handling food consumption, and rendering
 * the game screen.
 */
void Game::Run() {
  // Main game loop
  while (rules_.UpdateGameState(&snake_, &food_, map_)) {
    // Move the snake
    snake_.Move();
    
    // Generate new food if needed
    if (food_.IsConsumed()) {
      food_.Generate(map_);
    }
    
    // Draw the game map
    map_.Draw();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
    }
  }
  
  std::cout << "Game Over!" << std::endl;
}