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
 * @brief Construct a new Game Engine object
 */
GameEngine::GameEngine()
    : tank_(new Tank(0.0f, 0.0f)),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Destroy the Game Engine object
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * This method initializes the game state and runs the primary game loop,
 * handling updates to tanks, projectiles, and score tracking.
 */
void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // In a real implementation, this would contain the main game loop
    // For now, we'll just demonstrate the basic orchestration
    
    // Move the tank
    tank_->move(10.0f, 10.0f);
    
    // Fire a projectile
    projectile_ = tank_->fire().release(); // Release ownership for raw pointer
    
    // Move the projectile
    if (projectile_) {
        projectile_->move();
    }
    
    // Check for collisions (simplified for this example)
    if (projectile_ && tank_) {
        // Create a test tank at the same position as projectile to simulate collision
        Tank test_tank(projectile_->get_x(), projectile_->get_y());
        if (projectile_->check_collision(test_tank)) {
            score_->update();
        }
    }
    
    std::cout << "Game loop finished. Final score: " << score_->get_score() << "\n";
}