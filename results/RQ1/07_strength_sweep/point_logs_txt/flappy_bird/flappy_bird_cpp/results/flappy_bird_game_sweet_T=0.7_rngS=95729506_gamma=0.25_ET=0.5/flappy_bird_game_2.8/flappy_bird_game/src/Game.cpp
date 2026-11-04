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

Game::Game() = default;

void Game::run() {
  // Main game loop
  // In a real implementation, this would contain game logic
  // such as updating bird position, checking collisions, etc.
  // For now, we just demonstrate the orchestration of components.
  
  // Example of how components might be used in a game loop:
  // bird_.flap(); // Bird flaps
  // pipe_.move(); // Pipe moves
  // score_.update(); // Score updates
}