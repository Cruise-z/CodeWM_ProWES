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

// Constructor initializes game components
Game::Game() {}

// Run the main game loop
void Game::run() {
  // In a real implementation, this would contain the main game loop
  // For this exercise, we'll keep it minimal and focus on the core domain logic
  // The actual game loop would typically involve:
  // 1. Handling input (flap)
  // 2. Updating game state (bird fall, pipe movement)
  // 3. Collision detection
  // 4. Score updates
  // 5. Rendering (not implemented here)
  
  // Since this is a protocol test focused implementation, we'll just ensure
  // all components can be created and interact without crashing
  bird_.flap();
  bird_.fall();
  pipe_.move();
  score_.update();
}