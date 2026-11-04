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
 */
Game::Game() {}

/**
 * @brief Runs the main game loop.
 *
 * This method initializes the game components and enters
 * the main game loop where all game logic is processed.
 */
void Game::Run() {
    // Initialize game components
    const int map_width = 20;
    const int map_height = 20;
    
    // Create game components with initial parameters
    Map map(map_width, map_height);
    Snake snake({map_width / 2, map_height / 2});
    Food food;
    Rules rules;
    
    // Generate initial food position
    food.Generate(map_width, map_height, snake);
    
    // Game state variables
    std::int32_t score = 0;
    bool game_over = false;
    
    // Game loop
    while (!game_over) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw game elements
        map.Draw();
        // Note: In a real implementation, we would draw the snake and food here
        
        // Process input (simplified for this example)
        // In a real implementation, this would read actual keyboard input
        std::this_thread::sleep_for(std::chrono::milliseconds(500)); // Simulate game speed
        
        // Move snake (for this test version, move right)
        Point move_direction{1, 0}; // Move right
        snake.Move(move_direction);
        
        // Update game state
        rules.UpdateGameState(snake, food, map, score, game_over);
        
        // Check if food was consumed
        if (rules.CheckFoodConsumption(snake, food)) {
            snake.Grow();
            food.Consume();
            food.Generate(map_width, map_height, snake);
        }
        
        // Check for collisions
        if (rules.CheckCollision(snake, map)) {
            game_over = true;
        }
    }
    
    // Game over screen
    std::cout << "Game Over! Final Score: " << score << std::endl;
}