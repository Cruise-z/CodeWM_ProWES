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
 * Sets the initial game state to not game over.
 */
Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_(),
      game_over_(false) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method contains the primary game loop that handles input, updates
 * game state, and renders the game. It continues running until the game ends.
 */
void Game::Run() {
    // Draw the initial game state
    map_.Draw();
    snake_.Move();
    food_.Generate();
    
    // Check for collisions
    if (rules_.CheckCollision(snake_, map_)) {
        game_over_ = true;
    }
    
    // Check for food consumption
    if (rules_.CheckFoodConsumption(snake_, food_)) {
        snake_.Grow();
        food_.Consume();
        food_.Generate();
    }
    
    // Update game state
    rules_.UpdateGameState(snake_, food_, map_, game_over_);
}