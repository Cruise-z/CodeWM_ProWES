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
    // Basic game loop
    std::cout << "Starting game..." << std::endl;
    
    // Move tank
    tank_->move();
    
    // Fire projectile
    projectile_ = tank_->fire();
    
    // Move projectile
    projectile_->move();
    
    // Check for collisions
    if (projectile_->check_collision()) {
        score_->update(true);  // Hit detected
    }
    
    std::cout << "Game ended. Final score: " << score_->get_score() << std::endl;
}