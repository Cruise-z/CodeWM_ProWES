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
 * Initializes all game components including the tank, projectile,
 * and scoring system.
 */
GameEngine::GameEngine() : tank_(new Tank(0.0f, 0.0f)), 
                           projectile_(nullptr), 
                           score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method contains the primary game loop that updates game state,
 * handles user input, and renders the game.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Simple game loop for demonstration
    for (int i = 0; i < 5; ++i) {
        // Move tank
        tank_->move(1.0f, 1.0f);
        std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
        
        // Fire projectile
        projectile_ = tank_->fire().release(); // Release ownership for simplicity
        if (projectile_) {
            std::cout << "Projectile fired from tank\n";
            
            // Move projectile
            projectile_->move();
            std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
            
            // Check collision with tank (this is just a simple test)
            Tank test_tank(1.0f, 1.0f);
            if (projectile_->check_collision(test_tank)) {
                std::cout << "Projectile hit the test tank!\n";
                score_->update();
                std::cout << "Score updated. Current score: " << score_->get_score() << "\n";
            }
        }
    }
    
    std::cout << "Game over. Final score: " << score_->get_score() << "\n";
}