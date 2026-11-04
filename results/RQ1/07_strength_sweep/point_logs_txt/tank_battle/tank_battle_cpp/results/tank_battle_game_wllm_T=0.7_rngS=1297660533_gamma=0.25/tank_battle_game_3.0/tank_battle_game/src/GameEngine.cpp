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
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

// Run method implementation
void GameEngine::run() {
    // Initialize game components
    std::cout << "Game engine initialized." << std::endl;
    
    // Move tank
    tank_->move();
    std::cout << "Tank moved." << std::endl;
    
    // Fire projectile
    projectile_ = tank_->fire();
    if (projectile_) {
        std::cout << "Projectile fired." << std::endl;
        
        // Move projectile
        projectile_->move();
        std::cout << "Projectile moved." << std::endl;
        
        // Check collision (simple test case)
        // Using dummy values for collision test
        bool collision = projectile_->check_collision(100.0f, 100.0f, 10.0f);
        if (collision) {
            std::cout << "Collision detected!" << std::endl;
            score_->update();
            std::cout << "Score updated." << std::endl;
        }
    }
    
    std::cout << "Game engine finished." << std::endl;
}