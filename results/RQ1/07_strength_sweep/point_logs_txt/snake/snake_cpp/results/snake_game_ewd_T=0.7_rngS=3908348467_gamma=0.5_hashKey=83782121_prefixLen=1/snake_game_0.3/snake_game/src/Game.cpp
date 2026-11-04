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
 * @brief Constructs a new Game object.
 * 
 * Initializes the game components with default settings.
 */
Game::Game()
    : snake_({10, 10}),
      food_(),
      map_(20, 20),
      rules_() {
    // Generate initial food position
    food_.generate(map_.get_width(), map_.get_height());
}

/**
 * @brief Runs the main game loop.
 * 
 * This method starts the game and continues running until the game ends.
 * It handles the coordination between all game components.
 */
void Game::run() {
    GameState current_state = GameState::RUNNING;
    
    while (current_state == GameState::RUNNING) {
        // Clear screen (platform dependent)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map_.draw();
        snake_.move();
        food_.draw();
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            current_state = GameState::GAME_OVER;
            break;
        }
        
        // Check for food consumption
        if (rules_.check_food_consumption(snake_, food_)) {
            snake_.grow();
            food_.consume();
            food_.generate(map_.get_width(), map_.get_height());
        }
        
        // Update game state
        current_state = rules_.update_game_state(snake_, food_, map_, current_state);
        
        // Small delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(500));
    }
    
    // Game over screen
    std::cout << "Game Over! Final score: " << snake_.get_length() << std::endl;
}