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

Game::Game()
    : snake_(), food_(), map_(), rules_() {}

void Game::run() {
  // Initialize game state
  food_.generate(map_);
  
  // Main game loop
  while (true) {
    // Clear screen (platform dependent)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the current game state
    map_.draw(snake_, food_);
    
    // Check for collisions or win condition
    if (rules_.update_game_state(snake_, food_, map_) == false) {
      std::cout << "Game Over!" << std::endl;
      break;
    }
    
    // Move the snake
    snake_.move();
    
    // Brief pause to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}