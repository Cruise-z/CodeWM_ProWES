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
  /// @param x The x coordinate of the paddle's position.
  /// @param y The y coordinate of the paddle's position.
  void setPosition(int x, int y);

  /// @brief Gets the current x position of the paddle.
  /// @return The x coordinate of the paddle's position.
  int getX() const;

  /// @brief Gets the current y position of the paddle.
  /// @return The y coordinate of the paddle's position.
  int getY() const;

  /// @brief Sets the velocity of the paddle.
  /// @param dx The change in x position per frame.
  void setVelocity(int dx);

  /// @brief Gets the current x velocity of the paddle.
  /// @return The x velocity of the paddle.
  int getDX() const;

 private:
  // Paddle properties
  int x_;      ///< Current x position of the paddle
  int y_;      ///< Current y position of the paddle
  int dx_;     ///< Velocity in x direction
};

#endif  // INCLUDE_PADDLE_H_