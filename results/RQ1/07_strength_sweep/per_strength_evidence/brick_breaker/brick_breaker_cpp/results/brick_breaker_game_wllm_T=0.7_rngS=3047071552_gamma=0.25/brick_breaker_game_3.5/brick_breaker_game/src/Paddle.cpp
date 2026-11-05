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

#include "Paddle.h"

/**
 * @brief Construct a new Paddle object with default position and size.
 */
Paddle::Paddle()
    : x_(100.0f),
      y_(300.0f),
      width_(100.0f),
      height_(20.0f) {}

/**
 * @brief Destroy the Paddle object.
 */
Paddle::~Paddle() = default;

/**
 * @brief Move the paddle based on input.
 * 
 * @return std::string Status message of the paddle movement
 */
std::string Paddle::move() {
  // In a real implementation, this would take input to move the paddle
  // For now, we'll just return a status message
  return "Paddle moved";
}

/**
 * @brief Get the current x position of the paddle.
 * 
 * @return float The x coordinate of the paddle
 */
float Paddle::get_x() const {
  return x_;
}

/**
 * @brief Get the current y position of the paddle.
 * 
 * @return float The y coordinate of the paddle
 */
float Paddle::get_y() const {
  return y_;
}

/**
 * @brief Set the x position of the paddle.
 * 
 * @param x The new x coordinate
 */
void Paddle::set_x(float x) {
  x_ = x;
}

/**
 * @brief Set the y position of the paddle.
 * 
 * @param y The new y coordinate
 */
void Paddle::set_y(float y) {
  y_ = y;
}

/**
 * @brief Get the width of the paddle.
 * 
 * @return float The width of the paddle
 */
float Paddle::get_width() const {
  return width_;
}

/**
 * @brief Get the height of the paddle.
 * 
 * @return float The height of the paddle
 */
float Paddle::get_height() const {
  return height_;
}