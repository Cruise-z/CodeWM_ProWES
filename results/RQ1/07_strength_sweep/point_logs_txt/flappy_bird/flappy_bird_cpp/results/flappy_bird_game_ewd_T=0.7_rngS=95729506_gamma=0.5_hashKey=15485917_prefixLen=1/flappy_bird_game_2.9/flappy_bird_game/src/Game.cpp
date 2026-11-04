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
Game::Game() = default;

// Run the main game loop
void Game::run() {
  // In a real implementation, this would contain the main game loop
  // For this exercise, we'll just ensure the components are accessible
  // and demonstrate the orchestration between them
  
  // Example usage of the components
  bird_.flap();   // Make the bird flap
  pipe_.move();   // Move the pipe
  score_.update(); // Update the score
}