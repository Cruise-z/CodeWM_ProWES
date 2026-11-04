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
  // In a real implementation, this would contain the game loop logic
  // including input handling, updating game state, and rendering
  
  // For now, we'll just demonstrate the orchestration by calling methods
  // on our components
  
  // Example of orchestrating the bird to flap
  bird_.flap();
  
  // Example of moving the pipe
  pipe_.move();
  
  // Example of updating the score
  score_.update();
}