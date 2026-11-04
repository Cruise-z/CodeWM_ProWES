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

#include "Pipe.h"
#include <cstdlib>
#include <ctime>

Pipe::Pipe() {
  // Initialize pipe state
  // For simplicity, we'll use a fixed initial position
  // In a real implementation, this might be randomized or set based on game state
  position_x_ = 800;  // Start off-screen to the right
  position_y_ = 0;
  // Random height for the gap (between 100 and 400 pixels from top)
  gap_start_ = 100 + (std::rand() % 300);
}

void Pipe::move() {
  // Move the pipe leftward (decrease x position)
  // In a real game, this would be based on frame rate or delta time
  position_x_ -= 5;  // Move 5 pixels per frame
}

void Pipe::generate() {
  // Reset the pipe to start position
  position_x_ = 800;
  
  // Generate a new random gap position
  gap_start_ = 100 + (std::rand() % 300);
}