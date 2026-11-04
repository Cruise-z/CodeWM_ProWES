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

Game::Game() = default;

void Game::run() {
    // Initialize game components
    snake_.reset();
    
    // Generate initial food
    food_.generate({10, 10});
    
    // Main game loop
    bool game_running = true;
    while (game_running) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the map
        map_.draw();
        
        // Draw the snake
        std::cout << "Snake segments: ";
        auto segments = snake_.getSegments();
        for (const auto& segment : segments) {
            std::cout << "(" << segment.first << "," << segment.second << ") ";
        }
        std::cout << std::endl;
        
        // Draw the food
        if (food_.isAvailable()) {
            auto food_pos = food_.getPosition();
            std::cout << "Food at: (" << food_pos.first << "," << food_pos.second << ")" << std::endl;
        } else {
            std::cout << "Food consumed!" << std::endl;
        }
        
        // Move the snake
        snake_.move();
        
        // Check for collisions
        if (rules_.checkCollision(snake_, map_)) {
            std::cout << "Game Over! Snake collided with boundary or itself." << std::endl;
            game_running = false;
            break;
        }
        
        // Check for food consumption
        if (rules_.checkFoodConsumption(snake_, food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            // Simple strategy: generate at random position not occupied by snake
            bool new_food_generated = false;
            while (!new_food_generated) {
                int x = rand() % Map::getWidth();
                int y = rand() % Map::getHeight();
                std::pair<int, int> new_pos(x, y);
                
                // Check if new position is not occupied by snake
                bool occupied = false;
                for (const auto& segment : snake_.getSegments()) {
                    if (segment == new_pos) {
                        occupied = true;
                        break;
                    }
                }
                
                if (!occupied) {
                    food_.generate(new_pos);
                    new_food_generated = true;
                }
            }
        }
        
        // Update game state
        game_running = rules_.updateGameState(snake_, food_, map_);
        
        // Small delay for visualization
        #ifdef _WIN32
            Sleep(500);
        #else
            usleep(500000);  // 0.5 seconds
        #endif
    }
}