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

Game::Game() = default;

void Game::Run() {
  bool game_over = false;
  std::uint32_t score = 0;
  
  // Initial food generation
  food_.Generate(map_, snake_);
  
  while (!game_over) {
    // Clear screen (platform dependent)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the current state
    map_.Draw();
    snake_.Move(direction_);
    
    // Check collisions
    rules_.UpdateGameState(snake_, food_, game_over, score);
    
    // Check if food needs to be regenerated
    if (!food_.IsAvailable()) {
      food_.Generate(map_, snake_);
    }
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
  
  std::cout << "Game Over! Final Score: " << score << std::endl;
}