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
    : snake_(std::make_pair(10, 10)),
      food_(std::make_pair(5, 5)),
      map_(20, 20),
      rules_(),
      is_game_over_(false) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution by repeatedly
 * updating the game state, checking for collisions, and drawing
 * the current frame until the game ends.
 */
void Game::Run() {
  // Initialize food position
  food_.Generate(map_, snake_);
  
  while (!is_game_over_) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the current game state
    map_.Draw();
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Consume();
      food_.Generate(map_, snake_);
    }
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      is_game_over_ = true;
      break;
    }
    
    // In a real game, this would handle user input for snake direction
    // For this simplified version, we'll just move the snake forward
    snake_.Move(Direction::RIGHT);
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
  
  std::cout << "Game Over!" << std::endl;
}