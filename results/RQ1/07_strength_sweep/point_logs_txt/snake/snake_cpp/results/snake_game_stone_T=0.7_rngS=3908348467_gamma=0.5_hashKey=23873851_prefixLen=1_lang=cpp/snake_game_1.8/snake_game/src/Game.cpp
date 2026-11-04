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
#include <chrono>
#include <thread>

/**
 * @brief Construct a new Game object.
 * 
 * Initializes all game components including snake, food, map, and rules.
 */
Game::Game() {}

/**
 * @brief Run the main game loop.
 * 
 * Executes the game loop which handles user input, updates game state,
 * checks collisions, and renders the game.
 */
void Game::run() {
  // Initialize game components
  snake_ = Snake();
  food_ = Food();
  map_ = Map();
  rules_ = Rules();
  
  // Generate initial food
  food_.Generate(snake_, map_);
  
  // Game loop
  while (true) {
    // Clear screen (platform dependent)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game state
    map_.Draw(snake_, food_);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.Grow();
      
      // Generate new food
      food_.Generate(snake_, map_);
    }
    
    // Update game state
    GameState state = rules_.UpdateGameState(snake_, food_, map_);
    if (state == GameState::GAME_OVER) {
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
    
    // For demo purposes, we'll simulate movement
    // In a real implementation, this would handle user input
    snake_.Move(Direction::RIGHT);
  }
}