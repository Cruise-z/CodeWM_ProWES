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

Game::Game() {}

void Game::run() {
  // Main game loop
  // In a real implementation, this would contain the actual game loop logic
  // such as updating game state, handling input, rendering, etc.
  
  // For now, we'll just call the methods to demonstrate the orchestration
  bird_.flap();
  bird_.fall();
  pipe_.move();
  pipe_.generate();
  score_.update();
}