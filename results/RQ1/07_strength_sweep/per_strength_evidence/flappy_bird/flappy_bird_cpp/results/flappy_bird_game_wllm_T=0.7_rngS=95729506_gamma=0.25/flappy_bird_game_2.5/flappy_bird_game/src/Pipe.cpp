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

Pipe::Pipe() : x_position_(800.0f), y_top_position_(0.0f), y_bottom_position_(0.0f), width_(50.0f), gap_(150.0f) {
    // Initialize random seed
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    
    // Generate initial pipe positions
    generate();
}

void Pipe::move() {
    // Move pipe to the left
    x_position_ -= 2.0f;  // Adjust this value to change pipe speed
}

void Pipe::generate() {
    // Generate a random height for the top pipe
    // Assuming screen height is 600 pixels, leave some margin at top and bottom
    const float min_height = 50.0f;
    const float max_height = 500.0f;  // 600 (screen height) - 100 (gap) - 50 (bottom margin)
    
    y_top_position_ = static_cast<float>(std::rand()) / RAND_MAX * (max_height - min_height) + min_height;
    
    // Calculate bottom pipe position based on gap
    y_bottom_position_ = y_top_position_ + gap_;
}