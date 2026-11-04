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

Pipe::Pipe() 
    : x_position_(800.0f),
      y_position_(0.0f),
      passed_(false) {}

Pipe::~Pipe() = default;

void Pipe::move() {
  x_position_ -= kSpeed;
}

void Pipe::generate(float x_position) {
  x_position_ = x_position;
  y_position_ = 100.0f + static_cast<float>(rand()) / (static_cast<float>(RAND_MAX / (500.0f - 100.0f)));
  passed_ = false;
}

float Pipe::getX() const {
  return x_position_;
}

float Pipe::getY() const {
  return y_position_;
}

bool Pipe::isOffScreen() const {
  return x_position_ + kWidth < 0.0f;
}