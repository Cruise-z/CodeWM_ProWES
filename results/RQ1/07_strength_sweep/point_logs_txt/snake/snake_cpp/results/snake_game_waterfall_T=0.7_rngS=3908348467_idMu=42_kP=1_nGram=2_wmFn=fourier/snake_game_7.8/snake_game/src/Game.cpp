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

/**
 * @brief Construct a new Game object.
 *
 * Initializes all game components including the snake, food, map, and rules.
 */
Game::Game() : snake_(), food_(), map_(), rules_(snake_, food_, map_) {}

/**
 * @brief Run the main game loop.
 *
 * Executes the game loop which includes updating game state,
 * handling user input, rendering the game, and checking for game over conditions.
 */
void Game::Run() {
  // In a real implementation, this would contain the main game loop
  // with input handling, rendering, and state updates
  std::cout << "Starting Snake Game..." << std::endl;
  
  // For now, just demonstrate that components can be used
  snake_.Move();
  food_.Generate();
  map_.Draw();
  
  // Check game state
  if (rules_.CheckCollision()) {
    std::cout << "Game Over: Collision detected!" << std::endl;
    return;
  }
  
  if (rules_.CheckFoodConsumption()) {
    std::cout << "Food consumed! Snake growing..." << std::endl;
    snake_.Grow();
  }
  
  rules_.UpdateGameState();
  
  std::cout << "Game running... Snake length: " << snake_.GetLength() << std::endl;
}