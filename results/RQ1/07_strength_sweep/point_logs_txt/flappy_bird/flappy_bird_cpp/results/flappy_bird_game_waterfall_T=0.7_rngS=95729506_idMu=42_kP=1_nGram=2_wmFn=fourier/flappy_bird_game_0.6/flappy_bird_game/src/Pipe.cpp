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

// Default constructor initializes the pipe with default values
Pipe::Pipe() 
    : x_position_(400.0),
      top_pipe_y_(0.0),
      bottom_pipe_y_(0.0),
      width_(50.0),
      gap_(150.0) {
    // Seed the random number generator
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    // Generate initial pipe
    generate();
}

// Move the pipe horizontally to the left
void Pipe::move() {
    // Move pipe leftward
    x_position_ -= 3.0;  // Adjust this value to control pipe speed
    
    // Reset pipe position when it moves off screen
    if (x_position_ < -width_) {
        generate();
    }
}

// Generate a new pipe at a random height
void Pipe::generate() {
    // Generate a random height for the top pipe
    // Ensure there's enough space for the bird to pass through
    const int min_height = 50;
    const int max_height = 400;
    int random_height = min_height + (std::rand() % (max_height - min_height + 1));
    
    // Set positions
    top_pipe_y_ = random_height - 300;  // Top pipe starts above the random height
    bottom_pipe_y_ = random_height + gap_;  // Bottom pipe starts below the random height
}