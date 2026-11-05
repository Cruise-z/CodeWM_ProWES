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
 * Initializes all game components with default settings.
 */
Game::Game()
    : snake_(Point{10, 10}, 3),
      food_(),
      map_(20, 20),
      rules_(),
      is_running_(true) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game execution by calling
 * the appropriate methods on game components in the correct order.
 * The loop continues until the game ends.
 */
void Game::Run() {
    while (is_running_) {
        // Move the snake
        snake_.Move(Direction::RIGHT);  // Default direction, in a real game this would be controlled by input
        
        // Generate food if needed
        if (!food_.GetPosition().x && !food_.GetPosition().y) {  // Simple check if food is not active
            food_.Generate(Point{map_.GetWidth(), map_.GetHeight()});
        }
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            is_running_ = false;
            break;
        }
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();
            food_.Consume(food_.GetPosition());
        }
        
        // Update game state
        is_running_ = rules_.UpdateGameState(snake_, food_, map_);
        
        // Draw the map (in a real implementation, this would render the game)
        map_.Draw();
        
        // Brief pause to control game speed (for demonstration purposes)
        // In a real implementation, this would be handled by a proper game loop timing mechanism
        #ifdef _WIN32
            Sleep(100);  // Windows sleep
        #else
            usleep(100000);  // Unix sleep in microseconds
        #endif
    }
    
    std::cout << "Game Over!" << std::endl;
}