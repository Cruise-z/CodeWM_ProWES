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
  // Simple game loop that demonstrates the interaction between components
  // In a real implementation, this would contain more sophisticated logic
  // such as input handling, collision detection, etc.
  
  // Initialize the game state
  bird_.flap();  // Start the bird flapping
  pipe_.generate(400);  // Generate a pipe at x=400
  score_.update();  // Update score
  
  // Move the pipe
  pipe_.move();
  
  // Let the bird fall due to gravity
  bird_.fall();
  
  // Update score again
  score_.update();
}