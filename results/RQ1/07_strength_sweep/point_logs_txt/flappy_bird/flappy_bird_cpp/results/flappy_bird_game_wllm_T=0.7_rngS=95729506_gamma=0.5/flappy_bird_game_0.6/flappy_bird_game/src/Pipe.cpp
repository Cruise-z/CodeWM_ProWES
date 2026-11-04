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
/// Initializes the pipe's position and dimensions.
Pipe::Pipe()
    : x_position_(800.0),
      top_pipe_height_(0.0),
      bottom_pipe_height_(0.0),
      width_(80.0),
      gap_(200.0) {
    generate();
}

/// @brief Moves the pipe horizontally.
/// Updates the pipe's horizontal position to simulate movement.
void Pipe::move() {
    x_position_ -= 5.0;  // Move left at a constant speed
}

/// @brief Generates a new pipe at a random height.
/// Sets random heights for the top and bottom pipes while maintaining the gap.
void Pipe::generate() {
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis(100, 400);
    
    // Generate a random height for the top pipe
    top_pipe_height_ = dis(gen);
    
    // Calculate the bottom pipe height based on the gap and screen height
    // Assuming screen height is 600 pixels
    bottom_pipe_height_ = 600.0 - top_pipe_height_ - gap_;
}