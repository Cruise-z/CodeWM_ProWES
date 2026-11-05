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

Brick::Brick()
    : x_(360),
      y_(100),
      destroyed_(false) {}

Brick::~Brick() = default;

std::string Brick::destroy() {
  destroyed_ = true;
  return "Brick destroyed";
}

void Brick::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

int Brick::getX() const {
  return x_;
}

int Brick::getY() const {
  return y_;
}

int Brick::getWidth() const {
  return kWidth;
}

int Brick::getHeight() const {
  return kHeight;
}

bool Brick::isDestroyed() const {
  return destroyed_;
}