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
GameEngine::GameEngine() : tank_(nullptr), projectile_(nullptr), score_(nullptr) {
    initialize();
}

/**
 * @brief Initialize game components
 * 
 * Sets up the initial state of all game entities including
 * creating the tank, initializing the score, etc.
 */
void GameEngine::initialize() {
    // Create the main tank at position (0, 0)
    tank_ = new Tank(0, 0);
    
    // Create the scoring system
    score_ = new Score();
    
    // Initially no projectile
    projectile_ = nullptr;
}

/**
 * @brief Run the main game loop
 * 
 * This method initializes the game state and runs the main game loop
 * until the game ends. It handles tank movement, projectile firing,
 * collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting Tank Game...\n";
    
    // Example game loop - in a real implementation this would be more complex
    // and handle input, timing, and game state transitions
    
    // Move the tank
    tank_->move(10, 20);
    std::cout << "Tank moved to (" << tank_->get_x() << ", " << tank_->get_y() << ")\n";
    
    // Fire a projectile
    tank_->fire(5, 5);
    
    // In a real implementation, we'd have a proper projectile system
    // For now, just demonstrate that the tank fired
    std::cout << "Projectile fired from tank\n";
    
    // Update score
    score_->update(100);
    std::cout << "Score updated to " << score_->get_score() << "\n";
    
    std::cout << "Game loop completed.\n";
}