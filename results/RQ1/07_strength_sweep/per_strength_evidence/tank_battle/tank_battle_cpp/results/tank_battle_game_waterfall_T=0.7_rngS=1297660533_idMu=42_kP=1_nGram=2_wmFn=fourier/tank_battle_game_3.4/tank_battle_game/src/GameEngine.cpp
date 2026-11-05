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
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Run the main game loop
 * 
 * This method manages the game lifecycle including:
 * - Tank movement
 * - Tank firing
 * - Projectile movement
 * - Collision detection
 * - Score updates
 */
void GameEngine::run() {
    // Move the tank to a new position
    tank_->move(10.0f, 20.0f);
    
    // Fire a projectile from the tank
    Position fire_pos = tank_->fire();
    
    // Create a new projectile at the tank's firing position
    projectile_ = new Projectile(fire_pos.x, fire_pos.y, 1.0f, 1.0f);
    
    // Move the projectile
    projectile_->move();
    
    // Check if the projectile has hit something (simulated collision)
    Position proj_pos = projectile_->get_position();
    if (projectile_->check_collision(proj_pos)) {
        // Update score when projectile hits something
        score_->update(100);
    }
    
    // Clean up dynamically allocated memory
    delete projectile_;
    projectile_ = nullptr;
}