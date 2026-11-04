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

#include "Brick.h"
#include <utility>

Brick::Brick() : position_(0.0f, 0.0f), destroyed_(false) {}

std::string Brick::destroy() {
  // Mark the brick as destroyed
  destroyed_ = true;
  
  // Return success status
  return "Brick destroyed successfully";
}

std::pair<float, float> Brick::getPosition() const {
  return position_;
}

void Brick::setPosition(float x, float y) {
  position_.first = x;
  position_.second = y;
}

bool Brick::isDestroyed() const {
  return destroyed_;
}