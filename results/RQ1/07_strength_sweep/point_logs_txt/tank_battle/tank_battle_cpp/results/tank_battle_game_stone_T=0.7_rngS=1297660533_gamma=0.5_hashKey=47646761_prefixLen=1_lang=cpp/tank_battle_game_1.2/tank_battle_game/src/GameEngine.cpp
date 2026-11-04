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
 * @brief Construct a new GameEngine object
 */
GameEngine::GameEngine()
    : tank_(std::make_unique<Tank>(0, 0)),
      projectile_(nullptr),
      score_(std::make_unique<Score>()) {}

/**
 * @brief Run the main game loop
 * 
 * This method executes the game loop which:
 * 1. Updates tank positions
 * 2. Handles tank firing
 * 3. Moves projectiles
 * 4. Checks for collisions
 * 5. Updates scores
 */
void GameEngine::run() {
    // In a real implementation, this would contain the actual game loop logic
    // For now, we'll just demonstrate the basic structure
    
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    projectile_ = tank_->fire().release();
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
        
        // Check for collision with the tank (for demonstration purposes)
        // Note: In a real game, this would likely be with a target tank
        if (projectile_->check_collision(*tank_)) {
            score_->update(100);
        }
    }
}