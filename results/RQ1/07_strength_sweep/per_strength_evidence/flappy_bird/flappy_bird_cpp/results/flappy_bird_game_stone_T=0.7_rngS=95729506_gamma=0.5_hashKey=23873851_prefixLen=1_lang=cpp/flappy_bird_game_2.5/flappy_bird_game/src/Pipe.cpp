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

/// @brief Default constructor for Pipe
/// Initializes pipe with default properties
Pipe::Pipe()
    : x_position_(800.0),
      top_pipe_y_(0.0),
      top_pipe_height_(0.0),
      bottom_pipe_y_(0.0),
      bottom_pipe_height_(0.0),
      width_(80.0),
      speed_(3.0) {
  // Initialize random seed
  std::srand(static_cast<unsigned int>(std::time(nullptr)));
  // Generate initial pipe
  generate();
}

/// @brief Move the pipe horizontally towards the left
/// Updates the x position based on the pipe's speed
void Pipe::move() {
  x_position_ -= speed_;
}

/// @brief Generate a new pipe at the right edge of the screen
/// Creates a new pipe with random height for the top pipe
/// The bottom pipe is calculated based on the top pipe's height
void Pipe::generate() {
  // Reset x position to right edge
  x_position_ = 800.0;
  
  // Generate random height for top pipe (between 100 and 400 pixels)
  top_pipe_height_ = static_cast<double>(100 + std::rand() % 300);
  
  // Set top pipe y position to 0 (top of screen)
  top_pipe_y_ = 0.0;
  
  // Calculate bottom pipe parameters
  bottom_pipe_y_ = top_pipe_height_ + 200.0; // Gap between pipes is 200px
  bottom_pipe_height_ = 600.0 - bottom_pipe_y_; // Bottom pipe fills remaining space
  
  // Ensure bottom pipe height is positive
  if (bottom_pipe_height_ < 0) {
    bottom_pipe_height_ = 0.0;
  }
}