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
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <memory>

Game::Game()
    : snake_(std::make_unique<Snake>()),
      food_(std::make_unique<Food>()),
      map_(std::make_unique<Map>()),
      rules_(std::make_unique<Rules>()) {
}

void Game::run() {
  // Generate initial food
  food_->generate();
  
  // Main game loop
  while (true) {
    // Draw the current game state
    map_->draw();
    
    // Move the snake
    snake_->move();
    
    // Check for collisions
    if (rules_->check_collision(*snake_, *map_)) {
      break; // Game over
    }
    
    // Check for food consumption
    if (rules_->check_food_consumption(*snake_, *food_)) {
      // Grow the snake
      snake_->grow();
      
      // Consume the food
      food_->consume();
      
      // Generate new food
      food_->generate();
    }
    
    // Update game state
    rules_->update_game_state(*snake_, *food_, *map_);
  }
}