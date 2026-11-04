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

GameEngine::GameEngine() = default;

void GameEngine::run() {
  // Move the tank
  tank_.move(10, 10);
  
  // Fire a projectile
  if (tank_.fire()) {
    // Create projectile at tank's position
    Projectile projectile(tank_.get_position().x, tank_.get_position().y);
    
    // Move the projectile
    projectile.move();
    
    // Check for collision with target (simulated)
    // In a real implementation, this would check against actual targets
    if (projectile.check_collision(100, 100)) {
      // Update score when collision occurs
      score_.update(100);
    }
  }
}