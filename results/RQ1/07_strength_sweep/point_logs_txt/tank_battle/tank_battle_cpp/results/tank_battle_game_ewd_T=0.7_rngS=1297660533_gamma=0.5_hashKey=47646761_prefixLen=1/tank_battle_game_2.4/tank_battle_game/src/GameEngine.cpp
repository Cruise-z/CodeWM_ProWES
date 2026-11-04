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
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game flow including tank movement,
 * projectile firing, projectile movement, and collision detection.
 */
void GameEngine::run() {
    // Move the tank
    tank_->move(10, 20);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    if (projectile_ != nullptr) {
        // Move the projectile
        projectile_->move(5, 5);
        
        // Check for collision
        bool hit = projectile_->check_collision(5, 5);
        
        // Update score based on hit
        score_->update(hit);
    }
}