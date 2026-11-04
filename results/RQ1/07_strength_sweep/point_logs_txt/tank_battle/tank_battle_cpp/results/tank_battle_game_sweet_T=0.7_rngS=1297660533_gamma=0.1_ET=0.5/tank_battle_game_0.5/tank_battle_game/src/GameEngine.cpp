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
    : tank_(new Tank(0.0f, 0.0f)),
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
 * This method contains the primary game execution logic,
 * including updating game state, handling input, and rendering.
 */
void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Example game loop logic
    // In a real implementation, this would contain actual game logic
    // such as input handling, physics updates, rendering, etc.
    
    // Move tank
    tank_->move(1.0f, 1.0f);
    
    // Fire projectile
    projectile_ = tank_->fire().release();
    
    // Move projectile
    if (projectile_) {
        projectile_->move();
        projectile_->move();
    }
    
    // Check collision and update score
    if (projectile_) {
        Tank other_tank(10.0f, 10.0f);
        if (projectile_->check_collision(other_tank)) {
            score_->update();
        }
    }
    
    std::cout << "Game loop completed." << std::endl;
}