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

Pipe::Pipe() : x_(800.0f), y_(rand() % 200 + 50.0f) {}

void Pipe::move() {
  x_ -= kSpeed;
}

void Pipe::generate() {
  x_ = 800.0f;
  y_ = rand() % 200 + 50.0f;
}

float Pipe::GetX() const {
  return x_;
}

float Pipe::GetY() const {
  return y_;
}

float Pipe::GetWidth() const {
  return kWidth;
}

float Pipe::GetHeight() const {
  return kHeight;
}