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
 * @brief Runs the main game loop.
 * 
 * This method initializes the game components and manages the game flow,
 * including updating game state, handling user input, and rendering the game.
 */
void Game::run() {
    // Initialize game components
    Snake snake;
    Food food;
    Map map;
    Rules rules;
    
    // Generate initial food
    food.generate({10, 10});
    
    // Main game loop
    while (rules.updateGameState(snake, food, map)) {
        // In a real implementation, this would handle input and render the game
        // For now, we'll just simulate a simple game tick
        
        // Move the snake
        snake.move();
        
        // Check if food was consumed
        if (rules.checkFoodConsumption(snake, food)) {
            // Grow the snake
            snake.grow();
            
            // Generate new food at a different location
            // Note: In a real implementation, we'd want to ensure the new food
            // doesn't appear on top of the snake
            food.consume();
            food.generate({5, 5}); // Simplified - in practice, this should be a random valid position
        }
        
        // Check for collisions
        if (rules.checkBoundaryCollision(snake, map) || rules.checkSelfCollision(snake)) {
            // Game over condition
            break;
        }
        
        // Render the game (in a real implementation, this would draw the game state)
        map.draw();
        
        // Brief pause to make the game visible
        // In a real implementation, this would be replaced by proper timing
        // For now, we'll just add a small delay
        // usleep(100000); // 0.1 seconds
    }
    
    // Game over message
    std::cout << "Game Over!" << std::endl;
}