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
    std::cout << "Starting game..." << std::endl;
    
    // Move tank
    tank_.move(10);
    std::cout << "Tank moved to position: " << tank_.get_position() << std::endl;
    
    // Fire projectile
    Projectile proj = tank_.fire();
    std::cout << "Projectile fired from position: " << proj.get_position() << std::endl;
    
    // Move projectile
    proj.move(20);
    std::cout << "Projectile moved to position: " << proj.get_position() << std::endl;
    
    // Check collision
    bool hit = proj.check_collision(30, 0);
    std::cout << "Collision detected: " << (hit ? "Yes" : "No") << std::endl;
    
    // Update score if hit
    if (hit) {
        score_.update(100);
        std::cout << "Score updated to: " << score_.get_score() << std::endl;
    }
    
    std::cout << "Game ended." << std::endl;
}