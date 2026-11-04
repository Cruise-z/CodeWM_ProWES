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
 * @brief Constructs a new GameEngine object.
 */
GameEngine::GameEngine()
    : tank_(new Tank()),
      projectile_(nullptr),
      score_(new Score()) {}

/**
 * @brief Runs the main game loop.
 */
void GameEngine::run() {
  // Move the tank
  tank_->Move(5);
  
  // Fire a projectile
  projectile_ = tank_->Fire();
  
  // Move the projectile
  if (projectile_ != nullptr) {
    projectile_->Move(10);
  }
  
  // Check for collisions and update score
  if (projectile_ != nullptr) {
    // Simulate a collision with a target at position 15
    if (projectile_->CheckCollision(15, 0)) {
      score_->Update(100);
    }
  }
}