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
/// @brief Implementation of the pipe entities in the Flappy Bird game.

#include "Pipe.h"
#include <cstdlib>
#include <ctime>

/// @brief Constructs a new Pipe instance.
/// Initializes pipe positions and generates the first pipe.
Pipe::Pipe() : x_position_(800), top_pipe_y_(0), bottom_pipe_y_(0) {
  // Seed random number generator
  std::srand(static_cast<unsigned int>(std::time(nullptr)));
  generate();
}

/// @brief Moves the pipe horizontally to simulate scrolling.
/// Decreases the x-position to create the illusion of movement.
void Pipe::move() {
  x_position_ -= kPipeSpeed;
}

/// @brief Generates a new pipe at the right edge of the screen.
/// Randomly determines the gap position to create varying pipe heights.
void Pipe::generate() {
  // Reset x position to the right edge of the screen
  x_position_ = 800;
  
  // Generate a random height for the top pipe (between 50 and 400)
  int gap_position = std::rand() % 350 + 50;
  
  // Calculate pipe positions
  top_pipe_y_ = gap_position - kPipeGap;  // Top pipe extends upwards
  bottom_pipe_y_ = gap_position;          // Bottom pipe starts at gap position
}