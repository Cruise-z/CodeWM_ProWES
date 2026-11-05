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
      projectile_(new Projectile()),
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
 * This method initializes the game and runs the main game loop until
 * the game is over or explicitly stopped.
 */
void GameEngine::run() {
    // Initialize game state
    tank_->setPosition(0.0f, 0.0f);
    projectile_->setPosition(0.0f, 0.0f);
    
    // Main game loop
    while (true) {
        // Move tank
        tank_->move();
        
        // Fire projectile (for demonstration purposes)
        tank_->fire();
        
        // Move projectile
        projectile_->move();
        
        // Check for collisions
        if (projectile_->checkCollision(*tank_)) {
            // Update score when collision occurs
            score_->update();
            
            // Reset projectile position for next iteration
            projectile_->setPosition(0.0f, 0.0f);
        }
        
        // Break condition for demo purposes
        // In a real game, this would be replaced with proper game end conditions
        break;
    }
}