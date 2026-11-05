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

/// @file include/Brick.h
/// @brief Interface for the Brick entity class.

#ifndef INCLUDE_BRICK_H_
#define INCLUDE_BRICK_H_

#include <string>

/// @brief Brick class represents a brick entity in the game.
class Brick {
 public:
  /// @brief Constructs a new Brick object with default position and state.
  Brick();

  /// @brief Destroys the Brick object.
  ~Brick();

  /// @brief Checks if the brick is destroyed.
  /// @return True if the brick is destroyed, false otherwise.
  bool isDestroyed() const;

  /// @brief Destroys the brick.
  void destroy();

  /// @brief Sets the position of the brick.
  /// @param x The x coordinate of the brick's position.
  /// @param y The y coordinate of the brick's position.
  void setPosition(float x, float y);

  /// @brief Gets the current x position of the brick.
  /// @return The x coordinate of the brick's position.
  float getX() const;

  /// @brief Gets the current y position of the brick.
  /// @return The y coordinate of the brick's position.
  float getY() const;

  /// @brief Gets the width of the brick.
  /// @return The width of the brick.
  float getWidth() const;

  /// @brief Gets the height of the brick.
  /// @return The height of the brick.
  float getHeight() const;

 private:
  // Brick properties
  float x_;          ///< Current x position of the brick
  float y_;          ///< Current y position of the brick
  float width_;      ///< Width of the brick
  float height_;     ///< Height of the brick
  bool destroyed_;   ///< Flag indicating if the brick is destroyed
};

#endif  // INCLUDE_BRICK_H_