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
 * This method executes the primary game logic including:
 * - Updating tank positions
 * - Handling tank firing
 * - Moving projectiles
 * - Checking collisions
 * - Updating the score
 */
void GameEngine::run() {
    // Basic game loop simulation
    std::cout << "Starting game loop...\n";
    
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    // Move the projectile if it exists
    if (projectile_ != nullptr) {
        projectile_->move();
        
        // Check for collision
        bool collided = projectile_->check_collision();
        
        // Update score if collision occurred
        if (collided) {
            score_->increment_tanks_destroyed();
            score_->update(100); // Award points for destroying a tank
        }
    }
    
    std::cout << "Game loop completed.\n";
}