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
#include <thread>
#include <chrono>

/**
 * @brief Constructs a new Game instance.
 * 
 * Initializes all game components including the snake, food, map, and rules.
 * Sets up the initial game state.
 */
Game::Game()
    : snake_(std::pair<int, int>(5, 5)),
      food_(std::pair<int, int>(8, 8)),
      map_(10, 10),
      rules_() {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the primary game loop which handles user input, updates game
 * state, and renders the game. This method continues until the game ends.
 * 
 * @return int Exit status of the game loop
 */
int Game::run() {
    bool game_over = false;
    int score = 0;
    
    // Initialize food position
    food_.generate(map_.get_width(), map_.get_height(), snake_.get_body_positions());
    
    while (!game_over) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game state
        map_.draw();
        
        // Display score
        std::cout << "Score: " << score << std::endl;
        
        // Check for collisions or food consumption
        bool continue_game = rules_.update_game_state(snake_, food_, map_, game_over, score);
        
        if (!continue_game) {
            break;
        }
        
        // Move the snake (simple hardcoded movement for demo)
        // In a real implementation, this would handle user input
        snake_.move(Direction::RIGHT);
        
        // Check if food was consumed
        if (rules_.check_food_consumption(snake_, food_)) {
            snake_.grow();
            food_.generate(map_.get_width(), map_.get_height(), snake_.get_body_positions());
            score += 10;
        }
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            game_over = true;
        }
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    // Game over screen
    #ifdef _WIN32
        system("cls");
    #else
        system("clear");
    #endif
    
    std::cout << "Game Over!" << std::endl;
    std::cout << "Final Score: " << score << std::endl;
    
    return 0;
}