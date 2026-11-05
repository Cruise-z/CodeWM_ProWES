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
 * @brief Destroy the GameEngine object
 */
GameEngine::~GameEngine() = default;

/**
 * @brief Run the main game loop
 * 
 * This method initializes the game state and runs the primary game loop
 * until the game ends.
 */
void GameEngine::run() {
    // Initialize game state
    // In a more complex implementation, this would set up the game world
    
    // Example game loop logic
    // Move the tank
    tank_->move(10.0f, 10.0f);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
    }
    
    // Check for collisions
    if (projectile_) {
        // Create a test projectile for collision detection
        Projectile test_projectile(10.0f, 10.0f, 0.0f, 0.0f);
        if (projectile_->check_collision(test_projectile)) {
            // Update score when collision occurs
            score_->update(100);
        }
    }
}