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
 * @brief Constructs a new GameEngine instance
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(new Projectile()),
      score_(new Score()) {}

/**
 * @brief Runs the main game loop
 * 
 * This method initializes the game state and runs the primary game loop
 * until the game ends. It coordinates updates for all game entities
 * and handles game logic.
 */
void GameEngine::run() {
    std::cout << "Game started!" << std::endl;
    
    // Example game loop - in a real implementation this would be more complex
    // and handle input, rendering, etc.
    tank_->move();
    tank_->fire();
    projectile_->move();
    
    // Simple collision check for demonstration
    if (projectile_->check_collision()) {
        score_->update();
    }
    
    std::cout << "Game ended." << std::endl;
}