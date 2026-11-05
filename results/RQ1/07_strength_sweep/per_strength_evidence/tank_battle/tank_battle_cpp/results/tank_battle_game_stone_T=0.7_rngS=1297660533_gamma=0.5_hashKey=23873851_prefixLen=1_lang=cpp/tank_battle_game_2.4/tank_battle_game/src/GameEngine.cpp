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

GameEngine::GameEngine()
    : tank_(), projectile_(), score_() {}

void GameEngine::run() {
  // In a real implementation, this would contain the main game loop
  // For now, we'll just demonstrate the basic orchestration
  tank_.move();
  auto* projectile = tank_.fire();
  if (projectile != nullptr) {
    projectile->move();
    if (projectile->check_collision()) {
      score_.update(10);
    }
  }
}