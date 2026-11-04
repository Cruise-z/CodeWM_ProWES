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

// Default constructor initializes pipe at x=400 with random y positions
Pipe::Pipe() 
    : x_position_(400.0f),
      top_pipe_y_position_(0.0f),
      bottom_pipe_y_position_(0.0f),
      width_(50.0f),
      has_passed_bird_(false) {
    generate();
}

// Moves the pipe horizontally to the left
void Pipe::move() {
    x_position_ -= 2.0f;  // Adjust speed as needed
}

// Generates a new pipe at a random height
void Pipe::generate() {
    // Generate a random height for the gap (between 150 and 400)
    static std::mt19937 gen(std::time(nullptr));
    static std::uniform_int_distribution<> dis(150, 400);
    
    int gap_y = dis(gen);
    
    // Set top pipe at the top with gap
    top_pipe_y_position_ = gap_y - 300;  // Adjust as needed
    
    // Set bottom pipe at the bottom with gap
    bottom_pipe_y_position_ = gap_y + 100;  // Adjust as needed
    
    // Reset the flag
    has_passed_bird_ = false;
}

// Gets the current x position of the pipe
float Pipe::get_x_position() const {
    return x_position_;
}

// Gets the current y position of the top pipe
float Pipe::get_top_pipe_y_position() const {
    return top_pipe_y_position_;
}

// Gets the current y position of the bottom pipe
float Pipe::get_bottom_pipe_y_position() const {
    return bottom_pipe_y_position_;
}

// Gets the width of the pipe
float Pipe::get_width() const {
    return width_;
}

// Checks if the pipe has passed the bird's x position
bool Pipe::has_passed_bird() const {
    return has_passed_bird_;
}

// Resets the pipe's state
void Pipe::reset() {
    x_position_ = 400.0f;
    has_passed_bird_ = false;
}