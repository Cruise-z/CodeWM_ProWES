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
#include <random>

/// @brief Constructs a new Pipe instance.
/// Initializes the pipe with default values.
Pipe::Pipe()
    : x_position_(400.0),
      top_pipe_y_(0.0),
      bottom_pipe_y_(0.0),
      width_(50.0),
      gap_(150.0) {
  // Generate a random pipe height on construction
  generate();
}

/// @brief Moves the pipe horizontally.
/// This simulates the pipe moving towards the bird.
void Pipe::move() {
  // Move the pipe leftward (decrease x position)
  x_position_ -= 3.0;
}

/// @brief Generates a new pipe at a random height.
/// This creates a new pipe with a random gap position.
void Pipe::generate() {
  // Create random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis(100, 400);
  
  // Generate a random y position for the top pipe
  top_pipe_y_ = dis(gen);
  
  // Calculate the bottom pipe y position based on the gap
  bottom_pipe_y_ = top_pipe_y_ + gap_;
}