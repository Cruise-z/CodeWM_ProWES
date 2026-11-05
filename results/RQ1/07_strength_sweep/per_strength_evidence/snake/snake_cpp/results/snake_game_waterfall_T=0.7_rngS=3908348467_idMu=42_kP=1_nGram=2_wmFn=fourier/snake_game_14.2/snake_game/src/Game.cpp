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
#include <chrono>
#include <thread>

/**
 * @brief Constructs a new Game instance.
 *
 * Initializes all game components including the snake, food, map, and rules.
 */
Game::Game()
    : snake_(),
      food_(map_),
      rules_(map_) {
}

/**
 * @brief Runs the main game loop.
 *
 * Executes the game lifecycle including updating game state,
 * handling user input, and rendering the game.
 */
void Game::Run() {
    // Simple game loop - in a real implementation this would handle
    // input, timing, and more sophisticated state management
    std::cout << "Starting Snake Game..." << std::endl;
    
    // Initial draw
    map_.Draw();
    
    // Basic game loop
    bool game_over = false;
    while (!game_over) {
        // Process input (simplified for this example)
        // In a real implementation, this would check for user input
        
        // Update game state
        snake_.Move(Direction::RIGHT);  // Simplified movement
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            game_over = true;
            std::cout << "Game Over! Snake collided." << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();
            food_.Consume(map_, snake_);
            std::cout << "Food consumed! Snake grew." << std::endl;
        }
        
        // Update game state (could include scoring, etc.)
        rules_.UpdateGameState(snake_, food_, map_);
        
        // Draw updated game state
        map_.Draw();
        
        // Brief pause for visualization
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
}

/**
 * @brief Gets a reference to the Snake component.
 *
 * @return Reference to the Snake instance.
 */
Snake& Game::GetSnake() {
    return snake_;
}

/**
 * @brief Gets a reference to the Food component.
 *
 * @return Reference to the Food instance.
 */
Food& Game::GetFood() {
    return food_;
}

/**
 * @brief Gets a reference to the Map component.
 *
 * @return Reference to the Map instance.
 */
Map& Game::GetMap() {
    return map_;
}

/**
 * @brief Gets a reference to the Rules component.
 *
 * @return Reference to the Rules instance.
 */
Rules& Game::GetRules() {
    return rules_;
}