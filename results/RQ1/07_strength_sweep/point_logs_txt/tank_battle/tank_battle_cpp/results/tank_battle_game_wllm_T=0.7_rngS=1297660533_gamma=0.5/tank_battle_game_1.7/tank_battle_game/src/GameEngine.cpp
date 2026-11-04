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
    : tank_(std::make_unique<Tank>()),
      projectile_(nullptr),
      score_(std::make_unique<Score>()) {}

/**
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() = default;

/**
 * @brief Run the main game loop
 * 
 * This method controls the overall game flow by managing
 * tank movements, projectile updates, and collision detection.
 */
void GameEngine::run() {
    // Example game loop logic
    // In a real implementation, this would contain the actual game loop
    // with proper timing, input handling, rendering, etc.
    
    // For now, we'll just demonstrate the orchestration of entities
    tank_->move(10.0f, 10.0f);
    
    auto fire_pos = tank_->fire();
    projectile_ = new Projectile(fire_pos.x, fire_pos.y);
    
    projectile_->move();
    
    // Simple collision check (in a real game, this would be more complex)
    if (projectile_ && projectile_->check_collision(10.0f, 10.0f)) {
        score_->update(100);
    }
    
    // Clean up projectile
    delete projectile_;
    projectile_ = nullptr;
}