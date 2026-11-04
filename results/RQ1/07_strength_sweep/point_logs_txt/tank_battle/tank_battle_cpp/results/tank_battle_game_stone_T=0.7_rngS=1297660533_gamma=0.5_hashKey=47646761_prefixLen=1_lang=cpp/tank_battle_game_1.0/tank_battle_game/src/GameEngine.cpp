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
    : tank_(new Tank(0.0f, 0.0f)),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * This method orchestrates the game flow by:
 * 1. Moving tanks
 * 2. Handling tank firing
 * 3. Moving projectiles
 * 4. Checking collisions
 * 5. Updating scores
 */
void GameEngine::run() {
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate the basic structure
    
    // Move the tank
    tank_->move(10.0f, 10.0f);
    
    // Fire a projectile
    projectile_ = tank_->fire().release();
    
    // Move the projectile
    if (projectile_) {
        projectile_->move_by(5.0f, 5.0f);
    }
    
    // Check collision (this is a simplified example)
    if (projectile_ && tank_) {
        // In a real implementation, this would check against multiple tanks
        // For now, we're just demonstrating the interface usage
        bool collision = projectile_->check_collision(*tank_);
        if (collision) {
            score_->update();
        }
    }
}