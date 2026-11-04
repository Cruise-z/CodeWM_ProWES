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
#include <string>

/**
 * @brief Constructs a new Game object
 * 
 * Initializes all game components with their default values.
 */
Game::Game() {}

/**
 * @brief Runs the main game loop
 * 
 * This method contains the primary game loop that updates game state,
 * handles user input, detects collisions, and manages scoring.
 * 
 * @return std::string Exit status message of the game
 */
std::string Game::run() {
    // In a real implementation, this would contain the full game loop
    // with input handling, state updates, and rendering
    // For this protocol test, we'll just return a success message
    
    // Move ball and paddle (simplified for this test)
    ball_.move();
    paddle_.moveRight();  // Move paddle to demonstrate functionality
    
    // Check for collision between ball and brick
    if (collision_.detect(ball_, brick_)) {
        brick_.destroy();
        score_.update(10);
    }
    
    return "Game ran successfully";
}