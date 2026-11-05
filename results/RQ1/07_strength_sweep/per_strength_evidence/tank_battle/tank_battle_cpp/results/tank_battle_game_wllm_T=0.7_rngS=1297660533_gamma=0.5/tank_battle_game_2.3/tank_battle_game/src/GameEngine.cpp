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

// Constructor implementation
GameEngine::GameEngine() : tank_(nullptr), projectile_(nullptr), score_(nullptr) {
    // Initialize the game entities
    tank_ = new Tank(0, 0);  // Create tank at origin
    score_ = new Score();    // Initialize score
}

// Destructor implementation
GameEngine::~GameEngine() {
    // Clean up dynamically allocated memory
    delete tank_;
    delete projectile_;
    delete score_;
}

// Run method implementation
void GameEngine::run() {
    // Basic game loop simulation
    std::cout << "Starting game loop..." << std::endl;
    
    // Example of game logic:
    // 1. Move tank
    tank_->move(10, 10);
    
    // 2. Fire projectile
    projectile_ = tank_->fire();
    
    // 3. Move projectile
    if (projectile_ != nullptr) {
        projectile_->move();
    }
    
    // 4. Check collision (simplified example)
    if (projectile_ != nullptr) {
        bool collision = projectile_->check_collision(11, 11);
        if (collision) {
            score_->update(100);  // Update score on hit
        }
    }
    
    std::cout << "Game loop completed. Final score: " << score_->get_score() << std::endl;
}