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

GameEngine::GameEngine()
    : tank_(), projectile_(), score_() {}

void GameEngine::run() {
    std::cout << "Starting game loop...\n";
    
    // Example game loop logic
    // In a real implementation, this would contain the actual game loop
    // with input processing, state updates, and rendering
    
    // Move the tank
    tank_.move(10, 10);
    
    // Fire a projectile
    auto projectile = tank_.fire();
    if (projectile) {
        // Move the projectile
        projectile->move();
        
        // Check for collision (example target at 15, 15)
        bool hit = projectile->check_collision(15, 15);
        if (hit) {
            // Update score if hit
            score_.update(10);
        }
    }
    
    std::cout << "Final score: " << score_.get_score() << "\n";
}