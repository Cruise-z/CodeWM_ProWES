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
 * This method executes the game loop which:
 * 1. Updates tank positions
 * 2. Handles tank firing
 * 3. Moves projectiles
 * 4. Checks for collisions
 * 5. Updates scores
 */
void GameEngine::run() {
    // Simple game loop for demonstration
    // In a real implementation, this would likely involve more complex logic
    // including input handling, timing, and rendering
    
    // Move the tank
    tank_->move();
    
    // Fire a projectile
    projectile_ = tank_->fire().release(); // Release ownership to raw pointer
    
    if (projectile_) {
        // Move the projectile
        projectile_->move();
        
        // Check for collision with the tank (for demo purposes)
        // Note: In a real game, this would check against multiple tanks
        Tank target_tank(0, 0); // Simulated target tank at origin
        if (projectile_->check_collision(target_tank)) {
            // Update score when collision occurs
            score_->update(100);
        }
    }
    
    // Clean up projectile
    delete projectile_;
    projectile_ = nullptr;
    
    // Print current score for demonstration
    std::cout << "Current score: " << score_->get_points() << std::endl;
}

GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}