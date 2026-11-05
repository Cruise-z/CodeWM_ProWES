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
 * Initializes all game components including the snake,
 * food, map, and rules.
 */
Game::Game()
    : snake_(Snake({10, 10})),
      food_(Food({5, 5})),
      map_(Map(20, 20)),
      rules_(Rules(map_)) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution by repeatedly
 * calling the update cycle until the game ends.
 */
void Game::Run() {
  bool should_end = false;
  bool should_grow = false;
  
  while (!should_end) {
    // Move the snake
    snake_.Move();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_)) {
      should_end = true;
      break;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
      should_grow = true;
    }
    
    // Update game state
    rules_.UpdateGameState(&snake_, &food_, &should_grow, &should_end);
    
    // Draw the current state
    map_.Draw();
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
  
  std::cout << "Game Over!" << std::endl;
}