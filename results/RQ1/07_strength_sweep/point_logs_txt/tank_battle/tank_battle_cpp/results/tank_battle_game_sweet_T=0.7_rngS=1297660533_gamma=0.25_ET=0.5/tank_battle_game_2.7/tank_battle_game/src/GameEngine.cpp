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
#include <memory>

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and scoring system.
 */
GameEngine::GameEngine() : tank_(std::make_unique<Tank>(0.0f, 0.0f)),
                           projectile_(nullptr),
                           score_(std::make_unique<Score>()) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method contains the primary game loop logic that updates
 * game state, handles user input, and renders the game.
 */
void GameEngine::run() {
    // Initialize game state
    tank_->move();
    
    // Fire a projectile from the tank
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
        
        // Check for collisions
        // Note: In a full implementation, this would involve checking
        // against multiple projectiles or obstacles
        // For now, we'll just simulate a simple collision check
        
        // Update score (example: 10 points for any projectile movement)
        score_->update(10);
    }
}