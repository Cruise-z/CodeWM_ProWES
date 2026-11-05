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

Pipe::Pipe() : x_(800.0f), top_y_(0.0f), top_height_(0.0f), 
               bottom_y_(0.0f), bottom_height_(0.0f) {
  // Initialize random seed
  static bool seeded = false;
  if (!seeded) {
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
    seeded = true;
  }
  generate();
}

void Pipe::move() {
  x_ -= kSpeed_;
}

void Pipe::generate() {
  // Generate a random height for the top pipe
  top_height_ = static_cast<float>(std::rand() % 
    static_cast<int>(kMaxHeight_ - kMinHeight_) + static_cast<int>(kMinHeight_));
  
  // Calculate the y position of the top pipe
  top_y_ = 0.0f;
  
  // Calculate the y position of the bottom pipe
  bottom_y_ = top_height_ + kGap_;
  
  // Calculate the height of the bottom pipe
  bottom_height_ = 600.0f - bottom_y_;
  
  // Reset x position to the right edge
  x_ = 800.0f;
}

float Pipe::getX() const {
  return x_;
}

float Pipe::getTopY() const {
  return top_y_;
}

float Pipe::getTopHeight() const {
  return top_height_;
}

float Pipe::getBottomY() const {
  return bottom_y_;
}

float Pipe::getBottomHeight() const {
  return bottom_height_;
}

bool Pipe::isOffScreen() const {
  return x_ + kWidth_ < 0.0f;
}

bool Pipe::hasPassed(float bird_x) const {
  return bird_x > x_ + kWidth_;
}