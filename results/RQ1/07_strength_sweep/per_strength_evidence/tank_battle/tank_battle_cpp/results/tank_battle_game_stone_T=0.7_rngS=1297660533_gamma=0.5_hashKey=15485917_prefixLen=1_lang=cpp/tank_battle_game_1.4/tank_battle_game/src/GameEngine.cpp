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
 * Initializes the game engine with default settings and creates
 * the necessary game entities.
 */
GameEngine::GameEngine() : tank_(new Tank()), projectile_(nullptr), score_(new Score()) {}

/**
 * @brief Destroy the GameEngine object.
 * 
 * Cleans up any resources managed by the game engine.
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop.
 * 
 * Executes the primary game loop which handles tank movement,
 * projectile firing, projectile movement, collision detection,
 * and score updates.
 */
void GameEngine::run() {
    // Example game loop implementation
    std::cout << "Starting game loop...\n";
    
    // Move tank
    tank_->move(10, 10);
    std::cout << "Tank moved to position: (" 
              << tank_->get_position().first << ", " 
              << tank_->get_position().second << ")\n";
    
    // Fire projectile
    projectile_ = new Projectile(10, 10, 5, 5);
    std::cout << "Projectile fired from position: (" 
              << projectile_->get_position().first << ", " 
              << projectile_->get_position().second << ")\n";
    
    // Move projectile
    projectile_->move();
    std::cout << "Projectile moved to position: (" 
              << projectile_->get_position().first << ", " 
              << projectile_->get_position().second << ")\n";
    
    // Check collision (example with target at 15, 15)
    if (projectile_->check_collision(15, 15)) {
        std::cout << "Projectile hit target!\n";
        score_->update(100);
        std::cout << "Score updated to: " << score_->get_score() << "\n";
    } else {
        std::cout << "Projectile missed target.\n";
    }
    
    std::cout << "Game loop completed.\n";
}