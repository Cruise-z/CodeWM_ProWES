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

/// @brief Paddle class represents the game paddle entity.
class Paddle {
 public:
  /// @brief Constructs a new Paddle object with default position.
  Paddle();

  /// @brief Destroys the Paddle object.
  ~Paddle();

  /// @brief Moves the paddle according to its current velocity.
  void move();

  /// @brief Sets the position of the paddle.
  /// @param x The x-coordinate of the paddle's position.
  /// @param y The y-coordinate of the paddle's position.
  void setPosition(float x, float y);

  /// @brief Gets the x-coordinate of the paddle's position.
  /// @return The x-coordinate of the paddle's position.
  float getX() const;

  /// @brief Gets the y-coordinate of the paddle's position.
  /// @return The y-coordinate of the paddle's position.
  float getY() const;

  /// @brief Sets the velocity of the paddle.
  /// @param dx The change in x-coordinate per frame.
  void setVelocity(float dx);

  /// @brief Gets the x-component of the paddle's velocity.
  /// @return The x-component of the paddle's velocity.
  float getDX() const;

 private:
  // Paddle properties
  float x_;      ///< X-coordinate of the paddle's position
  float y_;      ///< Y-coordinate of the paddle's position
  float dx_;     ///< Change in x per frame
};

#endif  // INCLUDE_PADDLE_H_