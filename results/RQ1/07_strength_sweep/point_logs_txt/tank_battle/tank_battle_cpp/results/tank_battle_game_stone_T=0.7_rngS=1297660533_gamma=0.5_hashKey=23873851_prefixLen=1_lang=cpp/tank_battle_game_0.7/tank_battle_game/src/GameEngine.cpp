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
 * This method controls the overall game flow by coordinating
 * tank movement, firing, projectile movement, and collision detection.
 */
void GameEngine::run() {
    // Simple game loop for demonstration
    // In a real implementation, this would contain proper game loop logic
    // with timing, input handling, rendering, etc.
    
    // Move tank
    tank_->move();
    
    // Fire projectile (if tank is ready to fire)
    if (projectile_ == nullptr) {
        projectile_ = tank_->fire();
    }
    
    // Move projectile if exists
    if (projectile_ != nullptr) {
        projectile_->move();
        
        // Check collision
        if (projectile_->check_collision(100.0f, 100.0f)) {
            // Update score when projectile hits something
            score_->update(10);
            
            // Clean up projectile
            delete projectile_;
            projectile_ = nullptr;
        }
    }
}