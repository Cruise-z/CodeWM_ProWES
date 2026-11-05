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
 * @brief Constructs a new GameEngine instance.
 * 
 * Initializes all game components including the tank, projectile,
 * and scoring system.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * This method contains the primary game loop logic that updates
 * the game state and renders the game until termination conditions
 * are met.
 */
void GameEngine::run() {
    // Example game loop implementation
    std::cout << "Game engine started.\n";
    
    // Move tank
    tank_->move(10, 10);
    
    // Fire projectile
    projectile_ = tank_->fire();
    
    if (projectile_) {
        // Move projectile
        projectile_->move();
        
        // Check collision
        bool hit = projectile_->check_collision(10, 11);
        
        // Update score if hit
        if (hit) {
            score_->update(10);
        }
    }
    
    std::cout << "Final score: " << score_->get_score() << "\n";
    std::cout << "Game engine finished.\n";
}