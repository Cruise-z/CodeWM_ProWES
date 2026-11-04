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

/// @file Pipe.cpp
/// @brief Implementation file for the Pipe class that represents pipe entities in the game.

#include "Pipe.h"

/// @brief Constructs a new Pipe object.
/// Initializes the pipe with default values.
Pipe::Pipe()
    : x_(800.0),           // Start off-screen to the right
      top_pipe_y_(0.0),
      bottom_pipe_y_(0.0),
      width_(80.0),
      gap_(200.0),
      speed_(3.0) {}

/// @brief Moves the pipe horizontally.
/// Updates the horizontal position of the pipe based on its speed.
void Pipe::move() {
  x_ -= speed_;  // Move pipe to the left
}

/// @brief Generates a new pipe at the right edge of the screen.
/// Resets the pipe's horizontal position and sets random vertical positions
/// for the top and bottom pipes to create a gap.
void Pipe::generate() {
  x_ = 800.0;  // Reset to right edge of screen
  
  // Generate random vertical position for the gap
  // Ensure gap stays within screen boundaries
  const double min_top_height = 50.0;
  const double max_top_height = 400.0;
  top_pipe_y_ = min_top_height + static_cast<double>(rand()) / RAND_MAX * 
               (max_top_height - min_top_height);
  
  bottom_pipe_y_ = top_pipe_y_ + gap_;
}