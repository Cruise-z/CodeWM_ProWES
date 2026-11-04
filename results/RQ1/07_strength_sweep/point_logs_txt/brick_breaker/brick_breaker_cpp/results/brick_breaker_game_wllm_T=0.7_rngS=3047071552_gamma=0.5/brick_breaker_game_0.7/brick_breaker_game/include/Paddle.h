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
/// @brief Interface for the Paddle domain entity.

#ifndef INCLUDE_PADDLE_H_
#define INCLUDE_PADDLE_H_

#include <string>

/// @brief Paddle class represents the game paddle entity and its behavior.
class Paddle {
 public:
  /// @brief Constructs a new Paddle object with default position.
  Paddle();

  /// @brief Destroys the Paddle object.
  ~Paddle();

  /// @brief Moves the paddle according to its current velocity.
  void move();

  /// @brief Sets the position of the paddle.
  /// @param x X coordinate of the paddle's position.
  /// @param y Y coordinate of the paddle's position.
  void setPosition(float x, float y);

  /// @brief Sets the velocity of the paddle.
  /// @param dx Change in X position per frame.
  void setVelocity(float dx);

  /// @brief Gets the current X position of the paddle.
  /// @return X coordinate of the paddle's position.
  float getX() const;

  /// @brief Gets the current Y position of the paddle.
  /// @return Y coordinate of the paddle's position.
  float getY() const;

  /// @brief Gets the current X velocity of the paddle.
  /// @return Change in X position per frame.
  float getDx() const;

 private:
  // Paddle properties
  float x_;      ///< Current X position of the paddle.
  float y_;      ///< Current Y position of the paddle.
  float dx_;     ///< Change in X position per frame.
};

#endif  // INCLUDE_PADDLE_H_