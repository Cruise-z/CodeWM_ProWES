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
#include <chrono>
#include <thread>

Game::Game()
    : snake_(std::make_unique<Snake>()),
      food_(std::make_unique<Food>()),
      map_(std::make_unique<Map>()),
      rules_(std::make_unique<Rules>()) {
  // Initialize food at a valid position
  food_->generate(snake_->get_head_position(), snake_->get_body_positions());
}

void Game::run() {
  std::cout << "Starting Snake Game..." << std::endl;
  
  // Main game loop
  while (rules_->check_collision(*snake_, *map_) == false) {
    // Clear screen (platform dependent)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the current game state
    map_->draw();
    snake_->move();
    
    // Check if food was consumed
    if (rules_->check_food_consumption(*snake_, *food_)) {
      snake_->grow();
      food_->consume();
      food_->generate(snake_->get_head_position(), snake_->get_body_positions());
    }
    
    // Update game state
    rules_->update_game_state(*snake_, *food_, *map_);
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
  
  std::cout << "Game Over! Snake collided." << std::endl;
}