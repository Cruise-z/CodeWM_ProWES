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

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components including Snake, Food, Map, and Rules.
 * This constructor sets up the initial state of the game.
 */
Game::Game()
    : snake_(std::make_unique<Snake>()),
      food_(std::make_unique<Food>()),
      map_(std::make_unique<Map>()),
      rules_(std::make_unique<Rules>()) {
  // Initialize food position
  food_->Generate(*map_);
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles input, updates game state,
 * checks collisions, and renders the game. The loop continues until
 * a collision occurs or the game is explicitly stopped.
 */
void Game::Run() {
  // Main game loop
  while (rules_->CheckCollision(*snake_, *map_) == false) {
    // Clear screen (platform dependent)
    #ifdef _WIN32
      system("cls");
    #else
      system("clear");
    #endif
    
    // Draw the game elements
    map_->Draw();
    snake_->Move();
    food_->Generate(*map_);
    
    // Check for food consumption
    if (rules_->CheckFoodConsumption(*snake_, *food_)) {
      snake_->Grow();
      food_->Consume();
      food_->Generate(*map_);
    }
    
    // Update game state
    rules_->UpdateGameState(*snake_, *food_);
    
    // Small delay to control game speed
    // In a real implementation, this would be replaced with proper timing
    for (volatile int i = 0; i < 1000000; ++i) {}
  }
  
  // Game over message
  std::cout << "Game Over!" << std::endl;
}