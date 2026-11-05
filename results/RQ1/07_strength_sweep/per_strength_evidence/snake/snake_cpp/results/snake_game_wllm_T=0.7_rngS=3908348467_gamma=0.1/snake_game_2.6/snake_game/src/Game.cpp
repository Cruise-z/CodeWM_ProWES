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
#include <iostream>

Game::Game()
    : snake_(std::make_unique<Snake>()),
      food_(std::make_unique<Food>()),
      map_(std::make_unique<Map>()),
      rules_(std::make_unique<Rules>()) {
  // Initialize food at a starting position
  food_->generate(snake_->get_head_position(), snake_->get_body_positions());
}

void Game::run() {
  // Main game loop
  while (rules_->check_collision(*snake_, *map_) == false) {
    // Move the snake
    snake_->move();
    
    // Check if food is consumed
    if (rules_->check_food_consumption(*snake_, *food_)) {
      // Grow the snake
      snake_->grow();
      
      // Generate new food
      food_->generate(snake_->get_head_position(), snake_->get_body_positions());
    }
    
    // Update game state
    rules_->update_game_state(*snake_, *food_, *map_);
    
    // Draw the game state
    map_->draw(snake_->get_body_positions(), food_->get_position());
    
    // Add a small delay to control game speed
    // In a real implementation, this would be replaced with proper timing
    // For now, we'll just add a simple pause
    std::cout << "Press Enter to continue...";
    std::cin.get();
  }
  
  std::cout << "Game Over! Snake collided with itself or boundaries." << std::endl;
}