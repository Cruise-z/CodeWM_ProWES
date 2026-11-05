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

GameEngine::GameEngine()
    : tank_(new Tank(0.0f, 0.0f)),
      projectile_(nullptr),
      score_(new Score()) {}

void GameEngine::run() {
    // Main game loop
    std::cout << "Starting game loop...\n";
    
    // Move the tank
    tank_->move(1.0f, 1.0f);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Fire a projectile
    projectile_ = tank_->fire();
    std::cout << "Projectile fired from tank\n";
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
        
        // Check for collision with a target tank at position (10, 10)
        Tank target_tank(10.0f, 10.0f);
        bool collision = projectile_->check_collision(target_tank);
        std::cout << "Collision detected: " << (collision ? "yes" : "no") << "\n";
        
        // Update score if collision occurred
        if (collision) {
            score_->update(100);
            std::cout << "Score updated to " << score_->get_score() << "\n";
        }
    }
    
    std::cout << "Game loop completed.\n";
}