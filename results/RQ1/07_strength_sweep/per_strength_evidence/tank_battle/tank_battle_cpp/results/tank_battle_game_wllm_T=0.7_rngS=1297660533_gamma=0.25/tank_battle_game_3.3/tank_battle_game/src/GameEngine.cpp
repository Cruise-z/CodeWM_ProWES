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

GameEngine::GameEngine() {}

void GameEngine::run() {
  // Move the tank
  tank_.move(10, 0);
  
  // Fire a projectile
  // In a real implementation, this would create a new projectile object
  // For this minimal implementation, we'll just use the existing one
  projectile_ = Projectile(0, 0);  // Reset projectile to origin
  
  // Move the projectile
  projectile_.move();
  
  // Check for collision
  Tank enemy_tank(5, 0);  // Create a test tank at position (5,0)
  if (projectile_.check_collision(enemy_tank)) {
    // Update score if collision occurs
    score_.update();
  }
}