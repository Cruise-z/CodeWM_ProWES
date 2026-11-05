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
 * @brief Construct a new Game Engine object
 */
GameEngine::GameEngine()
    : tank_(new Tank(100, 100)),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Destroy the Game Engine object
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
 * 1. Moving the tank
 * 2. Allowing the tank to fire projectiles
 * 3. Moving projectiles
 * 4. Checking for collisions
 * 5. Updating the score when collisions occur
 */
void GameEngine::run() {
    // Move the tank
    tank_->move();
    
    // Allow the tank to fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
        
        // Check for collision with the tank
        if (projectile_->check_collision(*tank_)) {
            // Update score when collision occurs
            score_->update(100);
            
            // Clean up the projectile after collision
            delete projectile_;
            projectile_ = nullptr;
        }
    }
}