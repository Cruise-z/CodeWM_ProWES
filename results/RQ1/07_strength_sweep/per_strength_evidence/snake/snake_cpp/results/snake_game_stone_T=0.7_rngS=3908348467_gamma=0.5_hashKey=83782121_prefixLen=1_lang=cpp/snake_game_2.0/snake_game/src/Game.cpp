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
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components including the snake, food, map, and rules.
 */
Game::Game()
    : snake_(), food_(), map_(), rules_() {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles input, updates game state,
 * checks for collisions, and renders the game.
 */
void Game::run() {
  // In a more complete implementation, this would contain the actual game loop
  // with input handling, rendering, and timing controls.
  // For now, we'll just demonstrate the coordination of components.
  
  // Initialize game state
  food_.generate();
  
  // Example of using the components
  snake_.move();
  rules_.check_collision(snake_, map_);
  rules_.check_food_consumption(snake_, food_);
  
  // Draw the map (this would normally render to screen)
  map_.draw();
  
  // Update game state
  rules_.update_game_state(snake_, food_, map_);
}