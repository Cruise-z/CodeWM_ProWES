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
    : tank_(std::make_unique<Tank>(0, 0)),
      projectile_(nullptr),
      score_(std::make_unique<Score>()) {}

/**
 * @brief Destroy the Game Engine object
 */
GameEngine::~GameEngine() = default;

/**
 * @brief Run the main game loop
 */
void GameEngine::run() {
    // Simple game loop for demonstration
    // In a real implementation, this would contain more complex logic
    // including input handling, rendering, and game state management
    
    // Move tank
    tank_->move(1, 1);
    
    // Fire projectile
    projectile_ = tank_->fire().release();
    
    // Move projectile
    if (projectile_) {
        projectile_->move(1, 1);
    }
    
    // Check collision (simplified for this example)
    if (projectile_ && tank_) {
        // In a real game, this would check actual positions
        // For now, we'll just simulate a collision
        bool collision = projectile_->check_collision(*tank_);
        if (collision) {
            score_->update();
        }
    }
}