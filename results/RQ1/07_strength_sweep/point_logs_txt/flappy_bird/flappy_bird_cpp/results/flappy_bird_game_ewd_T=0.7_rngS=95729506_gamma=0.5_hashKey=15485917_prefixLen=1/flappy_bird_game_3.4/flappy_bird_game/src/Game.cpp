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
  // Initialize game components
  bird_.flap();  // Start the bird in a flapping motion
  pipe_.generate();  // Generate initial pipe

  // Main game loop
  while (true) {
    // Update bird movement
    bird_.fall();
    
    // Move pipes
    pipe_.move();
    
    // Check if pipe is off screen and regenerate if needed
    if (pipe_.is_off_screen()) {
      pipe_.generate();
    }
    
    // Update score (simplified - in a real game this would be more complex)
    score_.update();
    
    // Break condition for this simplified test version
    // In a real game, this would be replaced with actual game end conditions
    break;
  }
}