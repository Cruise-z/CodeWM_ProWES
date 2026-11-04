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
#include <thread>
#include <chrono>

Game::Game()
    : snake_(std::make_unique<Snake>(std::make_pair(10, 10))),
      food_(std::make_unique<Food>()),
      map_(std::make_unique<Map>(20, 20)),
      rules_(std::make_unique<Rules>()) {
}

void Game::run() {
  // Generate initial food
  food_->generate(map_->get_width() - 1, map_->get_height() - 1);
  
  char direction = 'R'; // Start moving right
  
  while (rules_->update_game_state(*snake_, *food_, *map_)) {
    // Move the snake
    snake_->move(direction);
    
    // Draw the game state
    map_->draw();
    std::cout << "Snake position: (" << snake_->get_head_position().first 
              << ", " << snake_->get_head_position().second << ")" << std::endl;
    std::cout << "Food position: (" << food_->get_position().first 
              << ", " << food_->get_position().second << ")" << std::endl;
    
    // Simple delay for visualization
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
  
  std::cout << "Game Over!" << std::endl;
}