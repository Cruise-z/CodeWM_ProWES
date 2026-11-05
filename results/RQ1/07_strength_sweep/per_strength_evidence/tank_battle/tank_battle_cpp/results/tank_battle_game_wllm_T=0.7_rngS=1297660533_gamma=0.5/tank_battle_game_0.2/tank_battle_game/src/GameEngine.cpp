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
 * This method initializes the game state and runs the main loop
 * until the game ends.
 */
void GameEngine::run() {
    // Initialize game state
    tank_->move(0, 0);
    
    // Example game loop - in a real implementation this would be more complex
    // and handle input, rendering, etc.
    while (true) {
        // Move tank
        tank_->move(10, 20);
        
        // Fire projectile
        projectile_ = tank_->fire();
        
        if (projectile_ != nullptr) {
            // Move projectile
            projectile_->move();
            
            // Check collision
            if (projectile_->check_collision(10, 21)) {
                // Update score when collision occurs
                score_->update(100);
                break; // End game for demo purposes
            }
        }
        
        // Break condition for demo
        break;
    }
}