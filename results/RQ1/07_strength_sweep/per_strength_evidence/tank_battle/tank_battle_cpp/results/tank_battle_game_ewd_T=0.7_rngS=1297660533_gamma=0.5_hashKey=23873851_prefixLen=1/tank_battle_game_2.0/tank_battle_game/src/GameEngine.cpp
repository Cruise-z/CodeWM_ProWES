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

// Constructor initializes game components
GameEngine::GameEngine() {}

// Run the main game loop
void GameEngine::run() {
  // Move the tank
  tank_.move();
  
  // Fire a projectile
  tank_.fire();
  
  // Move the projectile
  projectile_.move();
  
  // Check for collisions
  if (projectile_.check_collision()) {
    // Update score if collision occurs
    score_.update();
  }
}