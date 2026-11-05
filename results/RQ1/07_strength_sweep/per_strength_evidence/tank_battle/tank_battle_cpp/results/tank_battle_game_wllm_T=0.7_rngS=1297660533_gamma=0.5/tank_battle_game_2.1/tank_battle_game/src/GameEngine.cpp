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

#include "GameEngine.h"
#include "Tank.h"
#include "Projectile.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile, and score.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method contains the primary game loop logic which handles:
 * - Updating tank state
 * - Handling tank firing
 * - Moving projectiles
 * - Checking for collisions
 * - Updating the score
 * 
 * The loop continues until the game is explicitly stopped.
 */
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Game loop
    while (true) {
        // Move the tank
        tank_->move();
        
        // Handle tank firing (simple example: fire every 5 iterations)
        static int fire_counter = 0;
        fire_counter++;
        if (fire_counter >= 5) {
            // Fire a new projectile
            if (projectile_ == nullptr) {
                projectile_ = tank_->fire();
            }
            fire_counter = 0;
        }
        
        // Move the projectile if it exists
        if (projectile_ != nullptr) {
            projectile_->move();
            
            // Check for collision
            if (projectile_->check_collision()) {
                // Update score when projectile hits something
                score_->update();
                
                // Remove the projectile
                delete projectile_;
                projectile_ = nullptr;
            }
        }
        
        // Break condition for demo purposes - in a real game this would be more complex
        static int frame_count = 0;
        frame_count++;
        if (frame_count > 100) {
            break;
        }
    }
    
    std::cout << "Game over! Final score: " << score_->get_score() << std::endl;
}