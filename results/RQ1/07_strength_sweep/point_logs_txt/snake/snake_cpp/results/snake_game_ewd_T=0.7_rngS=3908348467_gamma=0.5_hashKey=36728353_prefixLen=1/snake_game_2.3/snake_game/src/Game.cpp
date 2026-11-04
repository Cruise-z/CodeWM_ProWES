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
 * Initializes the game components including snake, food, map, and rules.
 */
Game::Game()
    : snake_(Position{10, 10}),
      food_(map_),
      map_(20, 20),
      rules_(map_) {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which includes updating game state,
 * handling input, rendering, and checking for game over conditions.
 */
void Game::run() {
  // Initialize the game with a starting food position
  food_.generate(map_);
  
  // Main game loop
  while (true) {
    // Clear screen (platform dependent)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the map and game elements
    map_.draw();
    
    // Display game information
    std::cout << "Snake length: " << snake_.get_body().size() << std::endl;
    
    // Move the snake
    snake_.move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_)) {
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      // Grow the snake
      snake_.grow();
      
      // Generate new food
      food_.generate(map_);
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_);
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}