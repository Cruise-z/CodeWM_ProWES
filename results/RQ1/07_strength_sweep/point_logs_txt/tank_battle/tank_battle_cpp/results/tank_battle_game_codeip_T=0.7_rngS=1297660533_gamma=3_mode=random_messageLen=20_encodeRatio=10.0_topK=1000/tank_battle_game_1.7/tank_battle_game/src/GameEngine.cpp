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
 * @brief Run the main game loop
 */
void GameEngine::run() {
    std::cout << "Game started" << std::endl;
    
    // Move tank to a new position
    tank_->move(10.0f, 20.0f);
    
    // Fire a projectile
    projectile_ = tank_->fire();
    
    if (projectile_ != nullptr) {
        // Move projectile
        projectile_->move();
        
        // Check collision with target at (2, 0)
        bool hit = projectile_->check_collision(2.0f, 0.0f, 0.5f);
        
        if (hit) {
            // Update score when projectile hits target
            score_->update(100);
        }
    }
    
    std::cout << "Final score: " << score_->get_score() << std::endl;
    std::cout << "Game ended" << std::endl;
}