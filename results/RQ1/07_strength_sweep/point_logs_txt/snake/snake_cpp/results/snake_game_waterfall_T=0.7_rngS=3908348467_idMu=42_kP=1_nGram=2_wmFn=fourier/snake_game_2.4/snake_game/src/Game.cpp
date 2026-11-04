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
 * Initializes the game components with default settings.
 */
Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_(),
      is_game_over_(false) {}

/**
 * @brief Run the main game loop.
 *
 * Executes the game loop which includes updating game state,
 * handling input, rendering, and checking for game over conditions.
 */
void Game::Run() {
  // Generate initial food
  food_.Generate(map_.GetWidth() - 1, map_.GetHeight() - 1);
  
  // Main game loop
  while (!is_game_over_) {
    // In a real implementation, this would handle input, render, etc.
    // For this basic version, we'll just update the game state
    
    // Move the snake
    snake_.Move(Direction::kRight);  // Default movement for demo
    
    // Update game state
    is_game_over_ = !rules_.UpdateGameState(&snake_, &food_, map_);
    
    // Draw the map (placeholder for actual rendering)
    map_.Draw();
    
    // For demonstration, break after one iteration
    break;
  }
}