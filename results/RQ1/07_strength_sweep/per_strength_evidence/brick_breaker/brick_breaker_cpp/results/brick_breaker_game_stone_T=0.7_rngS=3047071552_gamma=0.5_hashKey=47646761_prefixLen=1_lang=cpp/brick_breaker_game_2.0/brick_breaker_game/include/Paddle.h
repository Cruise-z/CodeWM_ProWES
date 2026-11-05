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

#ifndef INCLUDE_PADDLE_H_
#define INCLUDE_PADDLE_H_

/// @brief Paddle entity controlled by the player
class Paddle {
 public:
  /// @brief Default constructor
  Paddle();

  /// @brief Move the paddle horizontally
  /// @param delta_x Change in X position
  void move(float delta_x);

  /// @brief Get the current X position of the paddle
  /// @return X position of the paddle
  float getPositionX() const;

  /// @brief Get the current Y position of the paddle
  /// @return Y position of the paddle
  float getPositionY() const;

  /// @brief Set the position of the paddle
  /// @param x New X position
  /// @param y New Y position
  void setPosition(float x, float y);

 private:
  /// @brief Current X position of the paddle
  float x_;

  /// @brief Current Y position of the paddle
  float y_;

  /// @brief Width of the paddle
  static constexpr float kWidth_ = 100.0f;

  /// @brief Height of the paddle
  static constexpr float kHeight_ = 20.0f;
};

#endif  // INCLUDE_PADDLE_H_