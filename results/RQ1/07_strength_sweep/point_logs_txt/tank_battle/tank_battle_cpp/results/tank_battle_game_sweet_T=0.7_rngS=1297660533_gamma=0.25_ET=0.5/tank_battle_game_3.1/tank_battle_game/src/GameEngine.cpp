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
  tank_.move(10, 20);
  
  // Fire a projectile from the tank
  Projectile projectile = tank_.fire();
  
  // Move the projectile
  projectile.move(15, 25);
  
  // Check for collision (simple test case)
  bool collided = projectile.check_collision(15, 25);
  
  // Update score if collision occurred
  if (collided) {
    score_.update(10);
  }
}