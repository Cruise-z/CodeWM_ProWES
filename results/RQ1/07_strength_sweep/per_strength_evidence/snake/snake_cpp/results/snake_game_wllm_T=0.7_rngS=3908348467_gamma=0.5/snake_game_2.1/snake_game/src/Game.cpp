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

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components with their default settings.
 */
Game::Game()
    : snake_(),
      food_(20, 20),
      map_(20, 20),
      rules_(),
      is_running_(false) {
}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game flow by calling the necessary
 * methods on the game components in the correct order.
 * 
 * @return bool True if the game ran successfully, false otherwise.
 */
bool Game::Run() {
    is_running_ = true;
    
    // Initialize food position
    food_.Generate(snake_.GetPosition(), map_.GetWidth(), map_.GetHeight());
    
    while (is_running_) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map_.Draw();
        snake_.GetPosition(); // Access to trigger any internal updates if needed
        food_.GetPosition();  // Access to trigger any internal updates if needed
        
        // Move the snake
        snake_.Move(Direction::RIGHT); // Example movement, in a real game this would be controlled by input
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            is_running_ = false;
            std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
            break;
        }
        
        // Check if food was consumed
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();
            food_.Consume();
            food_.Generate(snake_.GetPosition(), map_.GetWidth(), map_.GetHeight());
        }
        
        // Update game state
        rules_.UpdateGameState(snake_, food_, map_, is_running_);
        
        // Small delay to control game speed
        #ifdef _WIN32
            Sleep(500); // Windows sleep in milliseconds
        #else
            usleep(500000); // Linux sleep in microseconds
        #endif
    }
    
    return true;
}