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
 * @brief Constructs a new Game object.
 * 
 * Initializes all game components including the snake, food, map, and rules.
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
 * This method contains the primary game loop which handles input,
 * updates game state, and renders the game display until the game ends.
 */
void Game::run() {
  // Generate initial food
  food_.generate();
  
  // Main game loop
  while (true) {
    // Draw the current game state
    map_.draw();
    std::cout << "Score: " << rules_.get_score() << std::endl;
    
    // Simple input handling (in a real implementation, this would be more sophisticated)
    char input;
    std::cout << "Enter direction (w/a/s/d) or q to quit: ";
    std::cin >> input;
    
    if (input == 'q') {
      break;
    }
    
    // Move snake based on input
    switch (input) {
      case 'w': snake_.move('u'); break;
      case 's': snake_.move('d'); break;
      case 'a': snake_.move('l'); break;
      case 'd': snake_.move('r'); break;
      default: break;
    }
    
    // Check for food consumption
    bool food_consumed = rules_.check_food_consumption(snake_, food_);
    
    // Check for collisions
    bool collision_occurred = rules_.check_collision(snake_, map_);
    
    // Update game state
    bool game_continue = rules_.update_game_state(snake_, food_, map_, 
                                                  food_consumed, collision_occurred);
    
    // If game over, break the loop
    if (!game_continue) {
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // Add a small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}