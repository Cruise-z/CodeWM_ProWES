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
    : tank_(std::make_unique<Tank>(0.0f, 0.0f)),
      projectile_(nullptr),
      score_(std::make_unique<Score>()) {}

/**
 * @brief Run the main game loop
 */
void GameEngine::run() {
    // Example game loop logic
    // In a real implementation, this would contain the actual game loop
    // with updates, rendering, input handling, etc.
    
    // For this minimal implementation, we'll just demonstrate the basic
    // interactions between components
    
    // Move tank
    tank_->move(10.0f, 20.0f);
    
    // Fire projectile
    projectile_ = tank_->fire();
    
    // Move projectile
    if (projectile_) {
        projectile_->move();
    }
    
    // Check collision (simplified example)
    if (projectile_) {
        bool hit = projectile_->check_collision(15.0f, 20.0f, 1.0f);
        if (hit) {
            score_->update(100);
        }
    }
}