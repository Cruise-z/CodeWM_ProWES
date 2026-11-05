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
/// @brief Implementation file for the Pipe class that represents pipe entities in the Flappy Bird game.

#include "Pipe.h"
#include <cstdlib>
#include <ctime>

/// @brief Constructs a new Pipe object with default position.
Pipe::Pipe() : x_position_(800.0), top_pipe_y_(0.0), bottom_pipe_y_(0.0) {}

/// @brief Moves the pipe horizontally from right to left.
void Pipe::move() {
    // Move the pipe leftward at a constant speed
    x_position_ -= kPipeSpeed;
}

/// @brief Generates a new pipe at the right edge of the screen with random height.
void Pipe::generate() {
    // Generate a random height for the gap between pipes
    // The gap is centered around the middle of the screen
    const double gap_center = 300.0;
    
    // Randomly determine where the top pipe ends
    const double top_pipe_height = static_cast<double>(rand() % 200) + 100.0;
    
    // Calculate positions for both pipes
    top_pipe_y_ = top_pipe_height;
    bottom_pipe_y_ = top_pipe_height + kPipeGap;
    
    // Reset x position to the right edge of the screen
    x_position_ = 800.0;
}