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

/// @brief Default constructor for Pipe
Pipe::Pipe() 
    : x_position_(800.0),
      top_pipe_y_(0.0),
      bottom_pipe_y_(0.0),
      width_(80.0),
      gap_(200.0) {
    // Initialize random seed
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    generate();
}

/// @brief Move the pipe horizontally
void Pipe::move() {
    // Move pipe leftward
    x_position_ -= 5.0;
}

/// @brief Generate a new pipe at a random height
void Pipe::generate() {
    // Generate a random height for the top pipe
    // Ensure the gap stays within screen bounds
    const double min_top_height = 50.0;
    const double max_top_height = 400.0;
    
    top_pipe_y_ = min_top_height + static_cast<double>(std::rand()) / 
                 (static_cast<double>(RAND_MAX/(max_top_height - min_top_height)));
    
    // Calculate bottom pipe y position based on gap
    bottom_pipe_y_ = top_pipe_y_ + gap_;
}