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
#include <iostream>

void Game::run() {
  // Simple game loop for demonstration purposes
  // In a real implementation, this would contain more complex logic
  // including input handling, collision detection, etc.
  
  // Initialize game state
  std::cout << "Game started!" << std::endl;
  
  // Simulate a few frames of gameplay
  for (int i = 0; i < 5; ++i) {
    bird_.flap();      // Bird flaps
    pipe_.move();      // Pipe moves
    score_.update();   // Score updates
    
    std::cout << "Frame " << i+1 << ": Bird at y=" 
              << bird_.get_y_position() 
              << ", Pipe at x=" << pipe_.get_x_position()
              << ", Score=" << score_.get_score() << std::endl;
  }
  
  std::cout << "Game ended!" << std::endl;
}