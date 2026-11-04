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
#include <random>

/// @brief Constructs a new Pipe object with default position.
Pipe::Pipe() : x_position_(800.0), top_pipe_y_(0.0), bottom_pipe_y_(0.0) {}

/// @brief Moves the pipe horizontally from right to left.
void Pipe::move() {
    x_position_ -= kPipeSpeed;
}

/// @brief Generates a new pipe at the right edge of the screen with random height.
void Pipe::generate() {
    // Generate a random height for the top pipe between 50 and 400
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis(50, 400);
    
    top_pipe_y_ = dis(gen);
    bottom_pipe_y_ = top_pipe_y_ + kPipeGap;
    x_position_ = 800.0;  // Reset x position to the right edge
}