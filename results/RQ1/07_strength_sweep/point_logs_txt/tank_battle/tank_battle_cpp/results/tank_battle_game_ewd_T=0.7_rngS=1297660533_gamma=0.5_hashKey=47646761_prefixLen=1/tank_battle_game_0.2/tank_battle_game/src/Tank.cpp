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
#include "Projectile.h"
#include <memory>

/**
 * @brief Construct a new Tank object at specified position
 * 
 * @param x Initial x-coordinate of the tank
 * @param y Initial y-coordinate of the tank
 */
Tank::Tank(int x, int y)
    : x_(x),
      y_(y) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank in a specified direction
 * 
 * @param dx Change in x-coordinate
 * @param dy Change in y-coordinate
 */
void Tank::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * @return std::unique_ptr<Projectile> Pointer to the newly fired projectile
 */
std::unique_ptr<Projectile> Tank::fire() {
    return std::make_unique<Projectile>(x_, y_);
}

/**
 * @brief Get the current x-coordinate of the tank
 * 
 * @return int X-coordinate of the tank
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the tank
 * 
 * @return int Y-coordinate of the tank
 */
int Tank::get_y() const {
    return y_;
}