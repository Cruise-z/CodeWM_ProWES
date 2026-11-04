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
 * @brief Run the main game loop
 */
void GameEngine::run() {
    // Initialize game state
    tank_.move(0, 0);
    
    // Game loop
    while (true) {
        // Move tank
        tank_.move(10, 20);
        
        // Fire projectile
        auto projectile = tank_.fire();
        if (projectile != nullptr) {
            // Move projectile
            projectile->move();
            
            // Check collision with tank at position (0, 1)
            Tank target_tank;
            target_tank.move(0, 1);
            if (projectile->check_collision(target_tank)) {
                // Update score when collision occurs
                score_.update(100);
            }
        }
        
        // Break after one iteration for simplicity
        break;
    }
}