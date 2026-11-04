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
  while (true) {
    // In a real implementation, this would handle input, update game state,
    // check collisions, render graphics, etc.
    
    // For now, we'll just demonstrate the coordination between components
    bird_.flap();
    pipe_.move();
    score_.update();
    
    // Break condition for demo purposes
    // In a real game, this would be based on game over conditions
    break;
  }
}