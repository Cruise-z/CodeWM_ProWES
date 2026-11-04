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

/**
 * @brief Construct a new Brick object with default position and size.
 */
Brick::Brick()
    : x_(0.0f),
      y_(0.0f),
      width_(20.0f),
      height_(10.0f),
      destroyed_(false) {}

/**
 * @brief Destroy the Brick object.
 */
Brick::~Brick() = default;

/**
 * @brief Check if the brick is destroyed.
 * 
 * @return true If the brick is destroyed
 * @return false If the brick is active
 */
bool Brick::is_destroyed() const {
  return destroyed_;
}

/**
 * @brief Destroy the brick.
 * 
 * @return std::string Status message of the destruction
 */
std::string Brick::destroy() {
  destroyed_ = true;
  return "Brick destroyed";
}

/**
 * @brief Get the current x position of the brick.
 * 
 * @return float The x coordinate of the brick
 */
float Brick::get_x() const {
  return x_;
}

/**
 * @brief Get the current y position of the brick.
 * 
 * @return float The y coordinate of the brick
 */
float Brick::get_y() const {
  return y_;
}

/**
 * @brief Set the x position of the brick.
 * 
 * @param x The new x coordinate
 */
void Brick::set_x(float x) {
  x_ = x;
}

/**
 * @brief Set the y position of the brick.
 * 
 * @param y The new y coordinate
 */
void Brick::set_y(float y) {
  y_ = y;
}

/**
 * @brief Get the width of the brick.
 * 
 * @return float The width of the brick
 */
float Brick::get_width() const {
  return width_;
}

/**
 * @brief Get the height of the brick.
 * 
 * @return float The height of the brick
 */
float Brick::get_height() const {
  return height_;
}