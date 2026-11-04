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

/// @file include/Paddle.h
/// @brief Interface for the Paddle entity class.

#ifndef INCLUDE_PADDLE_H_
#define INCLUDE_PADDLE_H_

#include <string>

/// @brief Paddle class represents the paddle entity in the game.
class Paddle {
 public:
  /// @brief Constructs a new Paddle object with default position.
  Paddle();

  /// @brief Destroys the Paddle object.
  ~Paddle();

  /// @brief Moves the paddle left or right.
  /// @param direction Direction to move (-1 for left, 1 for right).
  void move(int direction);

  /// @brief Sets the position of the paddle.
  /// @param x The x coordinate of the paddle's position.
  /// @param y The y coordinate of the paddle's position.
  void setPosition(float x, float y);

  /// @brief Gets the current x position of the paddle.
  /// @return The x coordinate of the paddle's position.
  float getX() const;

  /// @brief Gets the current y position of the paddle.
  /// @return The y coordinate of the paddle's position.
  float getY() const;

  /// @brief Gets the width of the paddle.
  /// @return The width of the paddle.
  float getWidth() const;

  /// @brief Gets the height of the paddle.
  /// @return The height of the paddle.
  float getHeight() const;

 private:
  // Paddle properties
  float x_;      ///< Current x position of the paddle
  float y_;      ///< Current y position of the paddle
  float width_;  ///< Width of the paddle
  float height_; ///< Height of the paddle
};

#endif  // INCLUDE_PADDLE_H_