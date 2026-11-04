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
 * @brief Construct a new Game object
 * 
 * Initializes all game components including ball, paddle, bricks, 
 * collision detector, and score tracker.
 */
Game::Game() {}

/**
 * @brief Run the main game loop
 * 
 * Executes the primary game loop which handles updates, collision detection,
 * and rendering until the game ends.
 * 
 * @return std::string Status message indicating the result of the game run
 */
std::string Game::run() {
    // Initialize game components
    ball_.setPosition(400, 300);
    paddle_.setPosition(350, 550);
    brick_.setPosition(200, 100);
    
    // Simple game loop simulation
    for (int i = 0; i < 10; ++i) {
        // Move ball
        ball_.move();
        
        // Move paddle (simulated input)
        paddle_.move(1);
        
        // Check for collision
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            score_.update(10);
        }
    }
    
    return "Game completed successfully";
}