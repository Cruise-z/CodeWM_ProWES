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
    : tank_(new Tank()),
      projectile_(new Projectile()),
      score_(new Score()) {}

void GameEngine::run() {
    // Example game loop implementation
    std::cout << "Starting game..." << std::endl;
    
    // Move tank
    tank_->move(5);
    std::cout << "Tank moved to position: " << tank_->get_position() << std::endl;
    
    // Fire projectile
    // In a real implementation, this would create a new projectile
    // For now, we'll just use the existing one
    
    // Move projectile
    projectile_->move();
    std::cout << "Projectile moved to position: " << projectile_->get_position() << std::endl;
    
    // Check collision
    bool hit = projectile_->check_collision(tank_->get_position());
    std::cout << "Collision detected: " << (hit ? "Yes" : "No") << std::endl;
    
    // Update score if hit
    if (hit) {
        score_->update(true);
        std::cout << "Score updated to: " << score_->get_score() << std::endl;
    }
    
    std::cout << "Game ended." << std::endl;
}