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

// Default constructor
Pipe::Pipe() 
    : x_position_(800.0f),  // Start off-screen to the right
      top_pipe_y_position_(0.0f),
      bottom_pipe_y_position_(0.0f),
      width_(50.0f),
      has_been_passed_(false) {
    // Initialize random seed
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    generate();
}

// Move the pipe horizontally
void Pipe::move() {
    x_position_ -= 2.0f;  // Move left at a constant speed
}

// Generate a new pipe at a random height
void Pipe::generate() {
    // Generate a random height for the gap (between 150 and 400 pixels from top)
    const int gap_height = 150 + std::rand() % 251;  // 150 to 400
    
    // Set the top pipe height
    top_pipe_y_position_ = gap_height;
    
    // Set the bottom pipe height (starts after the gap)
    bottom_pipe_y_position_ = gap_height + 150;  // Gap size is 150 pixels
    
    // Reset the passed flag when generating a new pipe
    has_been_passed_ = false;
}

// Get the current x position of the pipe
float Pipe::get_x_position() const {
    return x_position_;
}

// Get the current y position of the top pipe
float Pipe::get_top_pipe_y_position() const {
    return top_pipe_y_position_;
}

// Get the current y position of the bottom pipe
float Pipe::get_bottom_pipe_y_position() const {
    return bottom_pipe_y_position_;
}

// Get the width of the pipe
float Pipe::get_width() const {
    return width_;
}

// Check if the pipe has moved off the screen
bool Pipe::is_off_screen() const {
    return x_position_ + width_ < 0.0f;
}

// Check if the bird has passed through the pipe
bool Pipe::has_been_passed() const {
    return has_been_passed_;
}

// Mark the pipe as passed
void Pipe::mark_as_passed() {
    has_been_passed_ = true;
}