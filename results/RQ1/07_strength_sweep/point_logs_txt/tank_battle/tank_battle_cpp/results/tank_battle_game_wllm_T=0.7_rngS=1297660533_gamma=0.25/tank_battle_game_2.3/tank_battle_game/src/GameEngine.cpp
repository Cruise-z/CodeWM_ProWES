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
 */
GameEngine::GameEngine() {}

/**
 * @brief Runs the main game loop.
 *        This method orchestrates the game's execution flow.
 */
void GameEngine::run() {
    // Initialize the game state
    std::cout << "Starting game..." << std::endl;
    
    // Move the tank
    tank_.move();
    
    // Fire a projectile
    auto projectile = tank_.fire();
    
    // Move the projectile
    if (projectile) {
        projectile->move();
        
        // Check for collisions
        if (projectile->check_collision()) {
            // Update score when collision occurs
            score_.update();
        }
    }
    
    // Print final game state
    std::cout << "Game ended. Score: " << score_.get_score() 
              << ", Tanks destroyed: " << score_.get_tanks_destroyed() << std::endl;
}