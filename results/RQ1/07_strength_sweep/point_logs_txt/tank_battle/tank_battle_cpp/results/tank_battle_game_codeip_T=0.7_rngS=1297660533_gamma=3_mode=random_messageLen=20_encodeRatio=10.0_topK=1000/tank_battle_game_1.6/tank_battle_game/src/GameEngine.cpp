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
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine() {}

/**
 * @brief Run the main game loop
 */
void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Initialize game state
    Tank tank(0.0f, 0.0f);
    Score score;
    
    // Main game loop
    for (int i = 0; i < 5; ++i) {
        std::cout << "Round " << (i+1) << std::endl;
        
        // Move tank
        tank.move(10.0f * i, 20.0f * i);
        std::cout << "Tank moved to (" << tank.get_x() << ", " << tank.get_y() << ")" << std::endl;
        
        // Fire projectile
        auto projectile = tank.fire();
        if (projectile != nullptr) {
            std::cout << "Projectile fired from tank" << std::endl;
            
            // Move projectile
            projectile->move();
            std::cout << "Projectile moved to (" << projectile->get_x() << ", " << projectile->get_y() << ")" << std::endl;
            
            // Check collision
            bool hit = projectile->check_collision(10.0f * i, 20.0f * i, 1.0f);
            if (hit) {
                std::cout << "Projectile hit target!" << std::endl;
                score.update(100);
                std::cout << "Score updated to: " << score.get_score() << std::endl;
            }
        }
    }
    
    std::cout << "Game ended. Final score: " << score.get_score() << std::endl;
}