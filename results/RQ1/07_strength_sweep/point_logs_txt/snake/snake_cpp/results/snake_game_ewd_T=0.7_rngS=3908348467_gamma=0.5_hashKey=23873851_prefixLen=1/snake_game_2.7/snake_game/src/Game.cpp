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

namespace snake_game {

Game::Game()
    : snake_({{10, 10}}, {1, 0}),  // Start in the middle, moving right
      food_(std::mt19937(std::chrono::steady_clock::now().time_since_epoch().count())),
      map_(20, 20),
      rules_() {
  // Initialize food position
  food_.Generate(snake_, std::mt19937(std::chrono::steady_clock::now().time_since_epoch().count()));
}

void Game::Run() {
  std::cout << "Starting Snake Game...\n";
  
  // Game loop
  while (true) {
    // Clear screen (platform dependent)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the current state
    map_.Draw();
    snake_.Move();
    
    // Check game state
    GameState state = Rules::UpdateGameState(snake_, food_, map_);
    
    // Handle game state
    switch (state) {
      case GameState::GAME_OVER:
        std::cout << "Game Over! Final score: " << snake_.GetBody().size() - 1 << "\n";
        return;
        
      case GameState::FOOD_CONSUMED:
        // Snake has grown, generate new food
        food_.Generate(snake_, std::mt19937(std::chrono::steady_clock::now().time_since_epoch().count()));
        break;
        
      case GameState::RUNNING:
        // Continue playing
        break;
    }
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}

}  // namespace snake_game