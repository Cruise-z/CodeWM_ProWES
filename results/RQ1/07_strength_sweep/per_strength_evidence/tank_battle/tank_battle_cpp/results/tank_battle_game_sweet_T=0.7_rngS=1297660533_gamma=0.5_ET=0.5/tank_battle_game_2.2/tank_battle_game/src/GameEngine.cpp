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

/**
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and score systems.
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, firing,
 * projectile movement, collision detection, and score updates.
 * This method continues until the game is explicitly stopped.
 */
void GameEngine::run() {
    // In a real implementation, this would contain the main game loop
    // For this minimal implementation, we'll just demonstrate the orchestration
    
    // Move the tank
    tank_->move();
    
    // Fire the tank (this creates a projectile)
    projectile_ = tank_->fire();
    
    // If a projectile was created, move it and check for collisions
    if (projectile_ != nullptr) {
        projectile_->move();
        bool hit = projectile_->check_collision();
        
        // Update score if collision occurred
        if (hit) {
            score_->update();
        }
    }
}