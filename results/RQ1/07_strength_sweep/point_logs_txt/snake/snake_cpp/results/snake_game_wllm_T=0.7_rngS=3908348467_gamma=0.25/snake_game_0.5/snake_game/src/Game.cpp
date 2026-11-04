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
    : snake_(),
      food_(),
      map_(),
      rules_() {}

void Game::Run() {
  // Initialize game state
  snake_.SetPosition({{10, 10}});  // Start snake in center
  food_.Generate();  // Generate initial food

  // Game loop
  while (true) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif

    // Draw the game state
    map_.Draw();
    snake_.GetPosition();  // This would normally be used to draw snake
    food_.Generate();      // This would normally be used to draw food

    // Update game state
    rules_.UpdateGameState(&snake_, &food_, map_);

    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
      std::cout << "Game Over! Snake collided with itself or boundaries." << std::endl;
      break;
    }

    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      snake_.Grow();
      food_.Generate();
    }

    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
}