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
#include <utility>

/**
 * @brief Construct a new Tank object at origin (0, 0).
 */
Tank::Tank() : x_(0), y_(0) {}

/**
 * @brief Destroy the Tank object.
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position.
 * 
 * @param x The new x-coordinate
 * @param y The new y-coordinate
 */
void Tank::move(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the current position of the tank.
 * 
 * @return A pair representing (x, y) coordinates
 */
std::pair<int, int> Tank::get_position() const {
    return std::make_pair(x_, y_);
}