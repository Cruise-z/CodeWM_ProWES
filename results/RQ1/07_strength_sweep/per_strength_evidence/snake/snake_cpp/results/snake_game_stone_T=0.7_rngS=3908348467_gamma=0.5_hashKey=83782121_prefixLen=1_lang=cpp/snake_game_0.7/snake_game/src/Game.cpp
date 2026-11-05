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

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components including Snake, Food, Map, and Rules.
 */
Game::Game()
    : snake_(std::make_unique<Snake>()),
      food_(std::make_unique<Food>()),
      map_(std::make_unique<Map>()),
      rules_(std::make_unique<Rules>()) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method contains the primary game execution logic, including
 * updating game state, handling user input, rendering the game, and
 * checking for game over conditions.
 */
void Game::Run() {
    // Initial food generation
    food_->Generate();
    
    // Main game loop
    while (rules_->UpdateGameState(*snake_, *food_, *map_)) {
        // In a real implementation, this would handle user input
        // For now, we just move the snake and redraw
        
        snake_->Move();
        
        // Simple delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
        
        // Redraw the map (in a real implementation, this would render to screen)
        map_->Draw();
    }
    
    std::cout << "Game Over!" << std::endl;
}