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
GameEngine::GameEngine() = default;

/**
 * @brief Runs the main game loop.
 * 
 * This method orchestrates the game flow by managing tank movement,
 * projectile firing and movement, and collision detection.
 */
void GameEngine::run() {
  // Move the tank
  tank_.move(10, 0);
  
  // Fire a projectile from the tank's position
  // In a real implementation, this would create a projectile at the tank's current position
  // For simplicity in this basic implementation, we'll just create a projectile at (0,0)
  // and move it manually to simulate firing
  
  // Move the projectile
  projectile_.move(5, 5);
  
  // Check for collisions
  if (projectile_.check_collision(10, 5)) {
    score_.update(true);  // Hit occurred
  } else {
    score_.update(false); // No hit
  }
}