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
#include <iostream>

GameEngine::GameEngine()
    : tank_(), projectile_(), score_() {}

void GameEngine::run() {
  // Initialize game state
  std::cout << "Game started!" << std::endl;
  
  // Move tank
  tank_.move(10, 20);
  
  // Fire projectile
  auto projectile = tank_.fire();
  
  // Move projectile
  projectile.move();
  
  // Check collision
  if (projectile.check_collision()) {
    score_.update(10);
  }
  
  // Print final score
  std::cout << "Final score: " << score_.get_score() << std::endl;
  
  std::cout << "Game ended!" << std::endl;
}