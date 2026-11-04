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
GameEngine::GameEngine() {}

/**
 * @brief Run the main game loop
 * 
 * This method initializes the game state and runs the main game loop
 * until the game ends. It handles tank movement, projectile firing,
 * collision detection, and score updates.
 */
void GameEngine::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Move the tank
    tank_.move();
    
    // Fire a projectile
    Projectile projectile = tank_.fire();
    
    // Move the projectile
    projectile.move();
    
    // Check for collisions
    if (projectile.check_collision()) {
        // Update score when projectile hits something
        score_.update(100);
    }
    
    std::cout << "Game ended. Final score: " << score_.get_score() << std::endl;
}