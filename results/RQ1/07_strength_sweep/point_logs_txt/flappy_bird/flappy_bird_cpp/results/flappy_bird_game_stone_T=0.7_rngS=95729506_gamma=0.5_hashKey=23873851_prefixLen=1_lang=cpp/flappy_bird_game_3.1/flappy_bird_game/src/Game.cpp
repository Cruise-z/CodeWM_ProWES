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
    // Update game entities
    bird_.flap();   // For now, just call flap to demonstrate the flow
    pipe_.move();   // Move pipes
    score_.update(); // Update score
    
    // In a real implementation, this would contain proper game loop logic
    // such as input handling, collision detection, and rendering
    // For this minimal implementation, we're just showing the orchestration
    
    // Break condition for testing purposes - in a real game this would be more complex
    break;
  }
}