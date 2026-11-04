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
 * Initializes all game components including Snake, Food, Map, and Rules.
 */
Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_(snake_, food_, map_),
      is_running_(true) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method controls the primary game flow, including updating game
 * state, checking for collisions, and rendering the game.
 */
void Game::Run() {
  while (is_running_) {
    // Move the snake
    snake_.Move();
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption()) {
      // Grow the snake when food is consumed
      snake_.Grow();
      
      // Generate new food
      food_.Generate();
    }
    
    // Check for collisions
    if (rules_.CheckCollision()) {
      is_running_ = false;
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Draw the game state
    map_.Draw();
    
    // In a real implementation, you would add a delay here
    // to control the game speed
  }
}