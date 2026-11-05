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
      projectile_(std::make_unique<Projectile>(0.0f, 0.0f)),
      score_(std::make_unique<Score>()) {}

/**
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() = default;

/**
 * @brief Run the main game loop
 * 
 * This method initializes the game state and executes the main game loop
 * which handles tank movement, firing, projectile updates, and collision detection.
 */
void GameEngine::run() {
    // Example game loop implementation
    // In a real game, this would contain more complex logic
    // and potentially a condition to break the loop
    
    // Move tank
    tank_->move(10.0f, 10.0f);
    
    // Fire projectile
    auto fire_pos = tank_->fire();
    projectile_ = std::make_unique<Projectile>(fire_pos.x, fire_pos.y);
    
    // Move projectile
    projectile_->move();
    
    // Check collision
    if (projectile_->check_collision(10.0f, 10.0f)) {
        score_->update(100);
    }
}