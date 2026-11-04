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
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

void GameEngine::run() {
    // Initialize the game state
    std::cout << "Game started" << std::endl;
    
    // Example game loop
    for (int i = 0; i < 5; ++i) {
        // Move tank
        tank_->move(i * 10.0f, i * 10.0f);
        std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")" << std::endl;
        
        // Fire projectile
        projectile_ = tank_->fire();
        if (projectile_) {
            std::cout << "Projectile fired" << std::endl;
            
            // Move projectile
            projectile_->move();
            std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")" << std::endl;
            
            // Check collision
            bool hit = projectile_->check_collision(50.0f, 50.0f, 5.0f);
            if (hit) {
                std::cout << "Projectile hit target!" << std::endl;
                score_->update(100);
                std::cout << "Score updated to: " << score_->get_score() << std::endl;
            }
        }
    }
    
    std::cout << "Final score: " << score_->get_score() << std::endl;
    std::cout << "Game ended" << std::endl;
}