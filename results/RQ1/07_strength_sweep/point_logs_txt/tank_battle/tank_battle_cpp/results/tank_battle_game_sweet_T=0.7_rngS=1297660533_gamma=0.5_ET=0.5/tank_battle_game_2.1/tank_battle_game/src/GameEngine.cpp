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
 * @brief Construct a new GameEngine object.
 * 
 * Initializes the game engine with default game state.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Destroy the GameEngine object.
 * 
 * Cleans up any resources held by the game engine.
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop.
 * 
 * Executes the game loop which handles tank movement, firing,
 * projectile movement, collision detection, and scoring updates.
 */
void GameEngine::run() {
    // Example game loop - in a real implementation this would be more complex
    // and handle input, rendering, etc.
    
    // Move tank
    update_tank();
    
    // Fire projectile
    if (tank_ != nullptr) {
        projectile_ = tank_->fire();
    }
    
    // Update projectile
    update_projectile();
    
    // Check collisions
    check_collisions();
    
    // Print current state for demonstration
    std::cout << "Game running...\n";
    if (tank_ != nullptr) {
        auto pos = tank_->get_position();
        std::cout << "Tank at: (" << pos.x << ", " << pos.y << ")\n";
    }
    if (projectile_ != nullptr) {
        auto pos = projectile_->get_position();
        std::cout << "Projectile at: (" << pos.x << ", " << pos.y << ")\n";
    }
    if (score_ != nullptr) {
        std::cout << "Score: " << score_->get_score() << "\n";
    }
}

/**
 * @brief Update tank state.
 * 
 * Handles tank movement logic.
 */
void GameEngine::update_tank() {
    if (tank_ != nullptr) {
        // Example movement - in a real game this would be driven by input
        tank_->move(10, 10);
    }
}

/**
 * @brief Update projectile state.
 * 
 * Handles projectile movement logic.
 */
void GameEngine::update_projectile() {
    if (projectile_ != nullptr) {
        // Example movement - in a real game this would be continuous
        projectile_->move(5, 5);
    }
}

/**
 * @brief Check for collisions between entities.
 * 
 * Detects collisions between projectiles and targets, updating score accordingly.
 */
void GameEngine::check_collisions() {
    if (projectile_ != nullptr && score_ != nullptr) {
        // Simple collision detection example
        auto proj_pos = projectile_->get_position();
        bool hit = projectile_->check_collision(proj_pos.x, proj_pos.y);
        
        if (hit) {
            // Update score when projectile hits target
            score_->update(100);
        }
    }
}