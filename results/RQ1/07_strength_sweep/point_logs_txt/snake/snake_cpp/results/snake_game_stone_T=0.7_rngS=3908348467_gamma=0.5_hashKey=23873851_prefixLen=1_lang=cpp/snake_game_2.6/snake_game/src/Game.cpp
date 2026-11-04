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
    : snake_(Position(10, 10)),
      food_(Position(15, 15)),
      map_(20, 20),
      rules_(),
      is_running_(false) {}

void Game::Run() {
  is_running_ = true;
  
  // Initialize food position
  food_.Generate(map_, snake_);
  
  while (is_running_) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    // Draw the map
    map_.Draw();
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, map_);
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      is_running_ = false;
      std::cout << "Game Over! Snake collided." << std::endl;
      break;
    }
    
    // Check if food was consumed
    if (food_.IsConsumed()) {
      snake_.Grow();
      food_.Generate(map_, snake_);
    }
    
    // Move the snake
    snake_.Move(Direction::kRight);  // For demo purposes, always move right
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}