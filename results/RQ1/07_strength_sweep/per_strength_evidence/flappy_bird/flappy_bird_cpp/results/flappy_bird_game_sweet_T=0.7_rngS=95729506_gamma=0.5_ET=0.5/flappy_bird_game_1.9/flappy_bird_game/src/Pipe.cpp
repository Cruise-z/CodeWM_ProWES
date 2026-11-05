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
/// @brief Implementation of the pipe entity in the Flappy Bird game.

#include "Pipe.h"
#include <cstdlib>
#include <ctime>

/// @brief Constructs a new Pipe instance.
/// Initializes pipe position and generates initial pipe.
Pipe::Pipe() : x_position_(800), top_pipe_bottom_(0), bottom_pipe_top_(0) {
  // Generate an initial pipe when the object is created
  generate();
}

/// @brief Moves the pipe horizontally towards the bird.
/// Decreases the x-coordinate to simulate movement.
void Pipe::move() {
  x_position_ -= kPipeSpeed;
}

/// @brief Generates a new pipe at the right edge of the screen.
/// Randomly determines the gap position to create a new pipe.
void Pipe::generate() {
  // Generate a random height for the top pipe bottom
  // Ensuring there's enough space for the bird to pass through
  top_pipe_bottom_ = rand() % 300 + 50;
  
  // Calculate the bottom pipe top based on the gap and top pipe bottom
  bottom_pipe_top_ = top_pipe_bottom_ + kPipeGap;
  
  // Reset x position to the right edge of the screen
  x_position_ = 800;
}