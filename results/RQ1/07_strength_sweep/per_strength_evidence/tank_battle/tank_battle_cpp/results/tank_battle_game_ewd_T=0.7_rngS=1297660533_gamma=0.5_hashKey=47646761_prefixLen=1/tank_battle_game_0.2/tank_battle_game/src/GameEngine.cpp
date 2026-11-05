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
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() = default;

/**
 * @brief Run the main game loop
 * 
 * This method executes the primary game loop which handles:
 * - Tank movement
 * - Tank firing
 * - Projectile movement
 * - Collision detection
 * - Score updates
 */
void GameEngine::run() {
    // Move the tank
    tank_->move(1, 0);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
    }
    
    // Check for collisions (simplified for this example)
    if (projectile_) {
        // Create a test tank at the same position as the projectile
        Tank test_tank(0, 0);
        
        // Check if collision occurred
        if (projectile_->check_collision(test_tank)) {
            // Update score when collision detected
            score_->update(100);
        }
    }
}