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
    // Initialize game state
    std::cout << "Game started" << std::endl;
    
    // Example game loop logic
    // In a real implementation, this would contain the actual game loop
    // with updates, rendering, input handling, etc.
    
    // For now, we'll just demonstrate the interaction between components
    tank_.move(10.0f, 20.0f);
    std::cout << "Tank moved to (" << tank_.get_x() << ", " << tank_.get_y() << ")" << std::endl;
    
    auto projectile = tank_.fire();
    if (projectile != nullptr) {
        std::cout << "Projectile fired from tank" << std::endl;
        projectile_->move();
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
        
        // Simple collision test
        bool hit = projectile_->check_collision(0.0f, 5.0f, 1.0f);
        if (hit) {
            std::cout << "Projectile hit target!" << std::endl;
            score_.update(100);
            std::cout << "Score updated to " << score_.get_score() << std::endl;
        }
    }
    
    std::cout << "Game ended" << std::endl;
}