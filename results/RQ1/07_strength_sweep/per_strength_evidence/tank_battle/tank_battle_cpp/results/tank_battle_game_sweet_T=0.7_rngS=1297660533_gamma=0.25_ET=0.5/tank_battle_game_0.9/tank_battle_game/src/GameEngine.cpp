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
GameEngine::GameEngine()
    : tank_(new Tank(0.0f, 0.0f)),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 * 
 * Executes the game loop which handles tank movement, projectile
 * firing and movement, collision detection, and score updates.
 */
void GameEngine::run() {
    // Initialize game state
    std::cout << "Starting game...\n";
    
    // Example game loop logic
    // In a real implementation, this would contain the actual game loop
    // with input handling, physics updates, rendering, etc.
    
    // Move tank
    tank_->move(10.0f, 10.0f);
    
    // Fire projectile
    projectile_ = tank_->fire().release();
    
    // Move projectile
    if (projectile_) {
        projectile_->move(20.0f, 20.0f);
        
        // Check collision (simplified for this example)
        // In a real implementation, this would check against all tanks
        Tank enemy_tank(20.0f, 20.0f);
        if (projectile_->check_collision(enemy_tank.get_x(), enemy_tank.get_y())) {
            score_->update();
        }
    }
    
    // Print current score
    std::cout << "Current score: " << score_->get_score() << "\n";
    std::cout << "Tanks destroyed: " << score_->get_destroyed_tanks() << "\n";
    
    std::cout << "Game ended.\n";
}