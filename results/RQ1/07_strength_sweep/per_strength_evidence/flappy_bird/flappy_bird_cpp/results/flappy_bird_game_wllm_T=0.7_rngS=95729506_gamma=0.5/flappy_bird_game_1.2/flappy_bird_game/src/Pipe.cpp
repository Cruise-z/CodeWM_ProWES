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
/// @brief Implementation of the pipe obstacle entities in the Flappy Bird game.

#include "Pipe.h"

/// @brief Constructs a new Pipe instance.
/// Initializes the pipe with default values.
Pipe::Pipe() : x_(800.0), top_height_(0.0), bottom_y_(0.0) {}

/// @brief Moves the pipe horizontally towards the bird.
/// Updates the pipe's horizontal position based on its speed.
void Pipe::move() {
    x_ -= kSpeed;
}

/// @brief Generates a new pipe pair at the right edge of the screen.
/// Sets the pipe positions to create a new gap for the bird to pass through.
void Pipe::generate() {
    // Reset x position to the right edge of the screen
    x_ = 800.0;
    
    // Generate random height for the top pipe (between 50 and 300)
    top_height_ = 50.0 + static_cast<double>(rand() % 250);
    
    // Calculate bottom pipe y position based on top pipe height and gap
    bottom_y_ = top_height_ + kGap;
}