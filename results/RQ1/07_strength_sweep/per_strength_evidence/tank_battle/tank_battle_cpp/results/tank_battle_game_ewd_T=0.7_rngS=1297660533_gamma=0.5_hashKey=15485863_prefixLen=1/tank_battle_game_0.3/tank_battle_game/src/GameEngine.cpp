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
    : tank_(new Tank(0, 0)),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Run the main game loop
 * 
 * This method executes the game loop which handles tank movement,
 * projectile firing and movement, collision detection, and scoring.
 */
void GameEngine::run() {
    // Example game loop logic
    std::cout << "Starting game loop...\n";
    
    // Move tank
    tank_->move(10, 10);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Fire projectile
    projectile_ = tank_->fire();
    if (projectile_) {
        std::cout << "Projectile fired from tank\n";
        
        // Move projectile
        projectile_->move();
        std::cout << "Projectile moved to (" << projectile_->get_x() << ", " << projectile_->get_y() << ")\n";
        
        // Check collision with a target tank at position (10, 10)
        Tank target_tank(10, 10);
        bool hit = projectile_->check_collision(target_tank);
        std::cout << "Collision detected: " << (hit ? "yes" : "no") << "\n";
        
        if (hit) {
            score_->update(100);
            std::cout << "Score updated to: " << score_->get_score() << "\n";
        }
    }
    
    std::cout << "Game loop ended.\n";
}