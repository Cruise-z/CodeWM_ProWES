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
    : x_position_(kInitialXPosition),
      top_y_(0.0f),
      bottom_y_(0.0f),
      off_screen_(false) {
  // Initialize random seed
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
  generate();
}

void Pipe::move() {
  x_position_ -= kPipeSpeed;
  
  // Mark as off-screen if moved completely off the left side
  if (x_position_ + kPipeWidth < 0) {
    off_screen_ = true;
  }
}

void Pipe::generate() {
  // Generate a random height for the top pipe
  const float random_height = static_cast<float>(std::rand()) / RAND_MAX * 
                              (kMaxPipeHeight - kMinPipeHeight) + kMinPipeHeight;
  
  top_y_ = random_height - kGapHeight;  // Top pipe starts above the gap
  bottom_y_ = random_height + kGapHeight;  // Bottom pipe starts below the gap
  
  // Reset off-screen flag
  off_screen_ = false;
  
  // Reset X position to initial
  x_position_ = kInitialXPosition;
}

float Pipe::getX() const {
  return x_position_;
}

float Pipe::getTopY() const {
  return top_y_;
}

float Pipe::getBottomY() const {
  return bottom_y_;
}

float Pipe::getWidth() const {
  return kPipeWidth;
}

bool Pipe::isOffScreen() const {
  return off_screen_;
}