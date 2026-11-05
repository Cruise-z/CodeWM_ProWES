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

#include "Ball.h"

/// @brief Construct a new Ball object
/// @param x Initial x coordinate
/// @param y Initial y coordinate
/// @param dx Initial x velocity
/// @param dy Initial y velocity
Ball::Ball(int x, int y, int dx, int dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/// @brief Move the ball according to its velocity
void Ball::move() {
    x_ += dx_;
    y_ += dy_;
}

/// @brief Get the current x coordinate
/// @return X coordinate
int Ball::getX() const {
    return x_;
}

/// @brief Get the current y coordinate
/// @return Y coordinate
int Ball::getY() const {
    return y_;
}