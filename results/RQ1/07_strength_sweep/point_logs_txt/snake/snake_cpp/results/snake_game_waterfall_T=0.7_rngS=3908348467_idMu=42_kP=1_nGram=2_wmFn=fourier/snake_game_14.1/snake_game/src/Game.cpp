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
    // Game loop
    while (true) {
        // In a real implementation, this would handle user input
        // For this protocol test version, we'll just simulate a simple update
        
        // Update game state
        rules_.UpdateGameState(snake_, food_, map_);
        
        // Draw the current game state
        map_.Draw(snake_, food_);
        
        // Simple delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
        
        // Break condition for demonstration (would be replaced with actual game end condition)
        if (rules_.CheckCollision(snake_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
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