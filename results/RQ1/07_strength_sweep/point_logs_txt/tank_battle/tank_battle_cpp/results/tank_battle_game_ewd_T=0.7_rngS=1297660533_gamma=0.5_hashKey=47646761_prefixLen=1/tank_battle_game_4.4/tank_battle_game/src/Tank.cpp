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

#include "Tank.h"

/**
 * @brief Constructs a new Tank object at the origin (0, 0).
 */
Tank::Tank() : x_(0), y_(0) {}

/**
 * @brief Moves the tank by the specified offset.
 * 
 * @param dx Change in x-coordinate
 * @param dy Change in y-coordinate
 */
void Tank::move(int dx, int dy) {
  x_ += dx;
  y_ += dy;
}

/**
 * @brief Gets the current x-coordinate of the tank.
 * 
 * @return Current x-coordinate
 */
int Tank::get_x() const {
  return x_;
}

/**
 * @brief Gets the current y-coordinate of the tank.
 * 
 * @return Current y-coordinate
 */
int Tank::get_y() const {
  return y_;
}