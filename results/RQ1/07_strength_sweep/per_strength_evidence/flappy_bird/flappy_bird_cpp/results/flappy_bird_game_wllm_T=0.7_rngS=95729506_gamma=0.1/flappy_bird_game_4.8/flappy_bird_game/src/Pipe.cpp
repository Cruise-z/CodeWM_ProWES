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

Pipe::Pipe() 
    : x_(800.0f),           // Start off-screen to the right
      y_top_(0.0f),         // Initialize positions
      y_bottom_(0.0f),
      width_(50.0f),        // Default pipe width
      gap_(150.0f),         // Default gap between pipes
      passed_(false) {      // Not yet passed by bird
    // Seed random number generator
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    // Generate initial pipe positions
    generate();
}

void Pipe::move() {
    // Move pipe leftward
    x_ -= 2.0f;  // Adjust speed as needed
}

void Pipe::generate() {
    // Reset the passed flag when generating a new pipe
    passed_ = false;
    
    // Randomly determine the height of the top pipe
    // Ensure there's enough space for the bird to pass through
    const int min_height = 50;
    const int max_height = 400;
    const int top_pipe_height = min_height + (std::rand() % (max_height - min_height));
    
    // Set pipe positions
    y_top_ = static_cast<float>(top_pipe_height);
    y_bottom_ = y_top_ + gap_;
}