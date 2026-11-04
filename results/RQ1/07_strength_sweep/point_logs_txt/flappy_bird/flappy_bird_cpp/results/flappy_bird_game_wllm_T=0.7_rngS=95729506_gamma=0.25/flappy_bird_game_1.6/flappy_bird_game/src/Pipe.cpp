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

Pipe::Pipe() : x_(800.0), y_(0.0), width_(50.0), gap_(150.0) {
    // Initialize random seed
    static bool seeded = false;
    if (!seeded) {
        std::srand(static_cast<unsigned int>(std::time(nullptr)));
        seeded = true;
    }
    
    // Generate initial pipe position
    generate();
}

void Pipe::move() {
    // Move pipe to the left
    x_ -= 2.0;
}

void Pipe::generate() {
    // Generate a random height for the top pipe
    // We ensure the gap stays within reasonable bounds
    const double min_height = 50.0;
    const double max_height = 400.0;
    y_ = static_cast<double>(std::rand() % static_cast<int>(max_height - min_height) + static_cast<int>(min_height));
}