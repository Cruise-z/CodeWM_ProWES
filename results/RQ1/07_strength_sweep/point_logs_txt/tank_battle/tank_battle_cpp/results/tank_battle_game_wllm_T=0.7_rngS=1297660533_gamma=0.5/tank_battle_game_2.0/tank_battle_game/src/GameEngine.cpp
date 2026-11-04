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
    : tank_(new Tank(kDefaultTankX_, kDefaultTankY_)),
      projectile_(nullptr),
      score_(new Score()) {}

void GameEngine::run() {
    // Simple game loop for demonstration
    std::cout << "Game started!" << std::endl;
    
    // Move tank
    tank_->move(10.0f, 10.0f);
    std::cout << "Tank moved to position: (" 
              << tank_->get_position().first << ", " 
              << tank_->get_position().second << ")" << std::endl;
    
    // Fire projectile
    projectile_ = tank_->fire();
    if (projectile_) {
        std::cout << "Projectile fired from tank at position: (" 
                  << projectile_->get_position().first << ", " 
                  << projectile_->get_position().second << ")" << std::endl;
        
        // Move projectile
        projectile_->move();
        std::cout << "Projectile moved to position: (" 
                  << projectile_->get_position().first << ", " 
                  << projectile_->get_position().second << ")" << std::endl;
        
        // Check collision
        bool collided = projectile_->check_collision(0.0f, 1.0f);
        std::cout << "Collision detected: " << (collided ? "Yes" : "No") << std::endl;
        
        // Update score if collision occurred
        if (collided) {
            score_->update(100);
            std::cout << "Score updated to: " << score_->get_score() << std::endl;
        }
    }
    
    std::cout << "Game ended!" << std::endl;
}