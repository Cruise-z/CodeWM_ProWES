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
      rules_(std::make_unique<Rules>()) {}

void Game::run() {
  // Initialize game state
  bool game_over = false;
  int32_t score = 0;
  
  // Generate initial food
  food_->Generate(*snake_, map_->GetWidth(), map_->GetHeight());
  
  // Main game loop
  while (!game_over) {
    // Clear screen (platform-specific)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game state
    map_->Draw();
    
    // Display score
    std::cout << "Score: " << score << std::endl;
    
    // Move the snake
    snake_->Move();
    
    // Check for collisions
    if (rules_->CheckSelfCollision(*snake_) || 
        rules_->CheckBoundaryCollision(*snake_, *map_)) {
      game_over = true;
      break;
    }
    
    // Check for food consumption
    if (rules_->CheckFoodConsumption(*snake_, *food_)) {
      // Grow the snake
      snake_->Grow();
      
      // Increase score
      score += rules_->kScorePerFood;
      
      // Generate new food
      food_->Generate(*snake_, map_->GetWidth(), map_->GetHeight());
    }
    
    // Update game state (could include win condition checks)
    rules_->UpdateGameState(*snake_, *food_, *map_, score, game_over);
    
    // Brief pause to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
  
  // Game over display
  #ifdef _WIN32
    system("cls");
  #else
    system("clear");
  #endif
  
  std::cout << "Game Over! Final Score: " << score << std::endl;
}