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
  // Initialize the game components
  bird_.flap();  // Start the bird falling
  pipe_.generate(800);  // Generate a pipe at x=800
  score_.update();  // Initialize score
  
  // Simple game loop - in a real implementation, this would be more complex
  // and handle input, rendering, etc.
  for (int i = 0; i < 100; ++i) {
    bird_.fall();  // Apply gravity
    pipe_.move();  // Move pipe
    score_.update();  // Update score
    
    // Check if pipe is off screen
    if (pipe_.is_off_screen()) {
      pipe_.generate(800);  // Generate new pipe
    }
    
    // Check if bird passed the pipe
    if (pipe_.has_been_passed()) {
      score_.update();  // Increase score
    }
  }
}