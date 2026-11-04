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
#include <memory>

/**
 * @brief Construct a new Game Engine object
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()),
      game_running_(true) {}

/**
 * @brief Destroy the Game Engine object
 */
GameEngine::~GameEngine() {
    delete tank_;
    delete projectile_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * This method initializes the game state and runs the main game loop
 * until the game ends. It handles tank movement, projectile firing,
 * collision detection, and score updates.
 */
void GameEngine::run() {
    // Example game loop implementation
    // In a real game, this would contain more complex logic
    // and potentially a condition to end the game
    
    // Move tank
    tank_->move(10, 20);
    
    // Fire projectile
    projectile_ = tank_->fire();
    
    // Move projectile
    if (projectile_) {
        projectile_->move();
    }
    
    // Check collision (simplified example)
    if (projectile_) {
        bool collided = projectile_->check_collision(100, 100);
        if (collided) {
            score_->update(1);  // Update score when collision occurs
        }
    }
}