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

#ifndef INCLUDE_BRICK_H_
#define INCLUDE_BRICK_H_

/// @brief Brick entity in the game
class Brick {
 public:
  /// @brief Default constructor
  Brick();

  /// @brief Destroy the brick
  void destroy();

  /// @brief Check if the brick is destroyed
  /// @return True if the brick is destroyed, false otherwise
  bool isDestroyed() const;

  /// @brief Get the current X position of the brick
  /// @return X position of the brick
  float getPositionX() const;

  /// @brief Get the current Y position of the brick
  /// @return Y position of the brick
  float getPositionY() const;

  /// @brief Set the position of the brick
  /// @param x New X position
  /// @param y New Y position
  void setPosition(float x, float y);

 private:
  /// @brief Current X position of the brick
  float x_;

  /// @brief Current Y position of the brick
  float y_;

  /// @brief Width of the brick
  static constexpr float kWidth_ = 80.0f;

  /// @brief Height of the brick
  static constexpr float kHeight_ = 30.0f;

  /// @brief Flag indicating if the brick is destroyed
  bool is_destroyed_;
};

#endif  // INCLUDE_BRICK_H_