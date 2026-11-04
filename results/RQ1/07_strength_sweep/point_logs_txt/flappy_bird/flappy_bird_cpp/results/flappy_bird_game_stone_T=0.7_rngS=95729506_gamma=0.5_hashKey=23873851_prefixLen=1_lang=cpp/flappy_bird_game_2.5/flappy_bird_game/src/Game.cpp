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

#include "Game.h"

void Game::run() {
  // Main game loop
  // In a real implementation, this would contain the game logic loop
  // with updates, rendering, and input handling
  // For this minimal implementation, we'll just call the methods
  // to demonstrate the orchestration
  
  // Example of how the game orchestration works:
  // 1. Bird flap (when player presses space)
  // 2. Pipe movement (continuously)
  // 3. Score update (when bird passes through pipes)
  
  // This is a simplified version for the protocol test
  bird_.flap();
  pipe_.move();
  score_.update();
}