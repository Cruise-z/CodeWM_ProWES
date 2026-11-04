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
  // Initialize the tank at position (0, 0)
  tank_.move(0, 0);
  
  // Fire a projectile from the tank
  Projectile projectile = tank_.fire();
  
  // Move the projectile
  projectile.move();
  
  // Check for collision with a target at position (5, 5)
  bool hit = projectile.check_collision(5, 5);
  
  // Update the score based on the result
  score_.update(hit);
}