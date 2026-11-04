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
    : x_position_(800.0f),
      top_y_position_(0.0f),
      bottom_y_position_(0.0f),
      width_(50.0f),
      gap_(150.0f) {
    // Initialize random seed
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    generate();
}

void Pipe::move() {
    // Move the pipe leftward
    x_position_ -= 2.0f;  // Adjust this value to control pipe speed
}

void Pipe::generate() {
    // Generate a random height for the top pipe
    // Ensure the gap stays within screen bounds
    const float min_top_height = 50.0f;
    const float max_top_height = 400.0f;  // Assuming screen height is around 600
    
    top_y_position_ = static_cast<float>(std::rand() % 
        static_cast<int>(max_top_height - min_top_height) + 
        static_cast<int>(min_top_height));
    
    // Calculate bottom pipe y position based on gap
    bottom_y_position_ = top_y_position_ + gap_;
}