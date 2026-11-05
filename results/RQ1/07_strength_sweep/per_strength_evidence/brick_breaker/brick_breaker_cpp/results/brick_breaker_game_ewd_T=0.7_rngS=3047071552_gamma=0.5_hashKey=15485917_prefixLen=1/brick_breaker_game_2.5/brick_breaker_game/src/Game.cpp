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
 */
Game::Game() {}

/**
 * @brief Destroy the Game object
 */
Game::~Game() {}

/**
 * @brief Run the main game loop
 * 
 * This method contains the primary game loop that updates game state
 * and handles user input until the game ends.
 * 
 * @return std::string Status message of the game run
 */
std::string Game::run() {
    // Initialize game objects
    ball_.setPosition(400, 300);
    ball_.setVelocity(2.0f, -2.0f);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    
    // Simple game loop for demonstration
    for (int i = 0; i < 10; ++i) {
        // Move ball
        ball_.move();
        
        // Move paddle (simple AI for demo)
        if (i % 2 == 0) {
            paddle_.move(-1);  // Move left
        } else {
            paddle_.move(1);   // Move right
        }
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's vertical velocity on paddle hit
            float vx = ball_.getVelocityX();
            float vy = -ball_.getVelocityY();
            ball_.setVelocity(vx, vy);
            
            // Update score
            score_.update();
        }
        
        // Check for brick collision
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick
            brick_.destroy();
            
            // Reverse ball's vertical velocity on brick hit
            float vx = ball_.getVelocityX();
            float vy = -ball_.getVelocityY();
            ball_.setVelocity(vx, vy);
            
            // Update score
            score_.update();
        }
        
        // Check for wall collision
        if (collision_.detectWallCollision(ball_, 800, 600)) {
            // Reverse ball's horizontal velocity on side wall hit
            float vx = -ball_.getVelocityX();
            float vy = ball_.getVelocityY();
            ball_.setVelocity(vx, vy);
        }
        
        // Display current state (for demonstration purposes)
        std::cout << "Ball at (" << ball_.getX() << ", " << ball_.getY() 
                  << ") | Paddle at (" << paddle_.getX() << ", " << paddle_.getY() 
                  << ") | Score: " << score_.getScore() << std::endl;
    }
    
    return "Game completed successfully";
}