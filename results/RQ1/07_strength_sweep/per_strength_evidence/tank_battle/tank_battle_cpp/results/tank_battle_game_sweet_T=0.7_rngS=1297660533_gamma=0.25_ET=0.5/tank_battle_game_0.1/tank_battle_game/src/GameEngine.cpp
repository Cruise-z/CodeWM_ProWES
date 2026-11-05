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
    : tank_(new Tank(0.0f, 0.0f)),
      projectile_(nullptr),
      score_(new Score()) {}

void GameEngine::run() {
    std::cout << "Starting game loop..." << std::endl;
    
    // Example game loop logic
    tank_->move(1.0f, 1.0f);
    projectile_ = tank_->fire();
    
    if (projectile_) {
        projectile_->move(1.0f, 1.0f);
        // In a real game, we would check for collisions here
        // For now, we'll just simulate a collision for testing purposes
        Tank enemy_tank(1.0f, 1.0f);
        if (projectile_->check_collision(enemy_tank)) {
            score_->update();
        }
    }
    
    std::cout << "Game over. Final score: " << score_->get_score() << std::endl;
}