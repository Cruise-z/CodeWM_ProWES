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
      map_(std::make_unique<Map>(20, 20)),
      rules_(std::make_unique<Rules>()) {
}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles input, updates game state,
 * checks collisions, and renders the game. The loop continues until the
 * game is over according to the rules.
 */
void Game::Run() {
  // Generate initial food
  food_->Generate(*map_);
  
  // Main game loop
  while (rules_->UpdateGameState(*snake_, *food_, *map_)) {
    // In a real implementation, this would handle input, update state,
    // check collisions, and render. For this minimal implementation,
    // we'll just move the snake and check state.
    snake_->Move();
    
    // For demonstration purposes, we'll print the snake's head position
    auto head_pos = snake_->GetHeadPosition();
    std::cout << "Snake head position: (" << head_pos.first << ", " 
              << head_pos.second << ")" << std::endl;
    
    // Brief pause to see the movement
    // In a real game, this would be replaced with proper timing
    // For now, we'll just break after one iteration to avoid infinite loop
    break;
  }
  
  std::cout << "Game over!" << std::endl;
}