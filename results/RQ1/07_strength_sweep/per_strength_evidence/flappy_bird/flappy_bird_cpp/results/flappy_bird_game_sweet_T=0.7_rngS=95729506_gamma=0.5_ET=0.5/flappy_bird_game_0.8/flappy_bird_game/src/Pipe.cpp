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
#include <random>

/// @brief Constructs a new Pipe object.
Pipe::Pipe()
    : position_x_(800.0),
      top_pipe_position_y_(0.0),
      bottom_pipe_position_y_(0.0),
      width_(80.0),
      gap_(200.0) {
  // Initialize random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis(100, 500);
  
  // Generate random height for the gap
  top_pipe_position_y_ = dis(gen);
  bottom_pipe_position_y_ = top_pipe_position_y_ + gap_;
}

/// @brief Moves the pipe horizontally.
void Pipe::move() {
  // Move pipe to the left
  position_x_ -= 5.0;
}

/// @brief Generates a new pipe at a random height.
void Pipe::generate() {
  // Reset position to the right side of the screen
  position_x_ = 800.0;
  
  // Re-generate random height for the gap
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis(100, 500);
  
  top_pipe_position_y_ = dis(gen);
  bottom_pipe_position_y_ = top_pipe_position_y_ + gap_;
}