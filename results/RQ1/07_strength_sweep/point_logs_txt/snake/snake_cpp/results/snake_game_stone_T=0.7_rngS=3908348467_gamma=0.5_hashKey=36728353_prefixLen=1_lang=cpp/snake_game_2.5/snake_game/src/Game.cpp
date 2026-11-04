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
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components including the snake, food,
 * map, and rules.
 */
Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_() {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method executes the game loop, handling input, updating
 * game state, and rendering the game display until the game ends.
 */
void Game::run() {
  // Generate initial food
  food_.generate(snake_, map_.get_width(), map_.get_height());
  
  // Main game loop
  while (rules_.check_collision(snake_, map_) == false) {
    // Clear screen (platform dependent)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the current game state
    map_.draw(snake_, food_, map_.get_width(), map_.get_height());
    
    // Move the snake
    snake_.move();
    
    // Check if food was consumed
    if (rules_.check_food_consumption(snake_, food_)) {
      // Grow the snake
      snake_.grow();
      
      // Generate new food
      food_.generate(snake_, map_.get_width(), map_.get_height());
    }
    
    // Update game state
    rules_.update_game_state(&snake_, &food_, map_, map_.get_width(), map_.get_height());
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
  
  // Game over message
  std::cout << "Game Over! Snake length: " << snake_.get_length() << std::endl;
}