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
#include "Bird.h"
#include "Pipe.h"
#include "Score.h"

void Game::run() {
  // Main game loop
  while (true) {
    // In a real implementation, this would handle input, update game state,
    // render graphics, etc. For this minimal implementation, we'll just
    // demonstrate the interaction between components.
    
    // Example of how components might interact in a real game loop:
    // bird_.flap(); // Handle input to make bird flap
    // pipe_.move(); // Move pipes to the left
    // score_.update(); // Update score if bird passes pipe
    
    // For now, we'll just call methods to show they exist and can be called
    bird_.fall();  // Bird falls due to gravity
    pipe_.move();  // Pipe moves to the left
    score_.update(); // Score updates
    
    // Break condition for demo purposes
    // In a real game, this would be replaced with proper game logic
    break;
  }
}