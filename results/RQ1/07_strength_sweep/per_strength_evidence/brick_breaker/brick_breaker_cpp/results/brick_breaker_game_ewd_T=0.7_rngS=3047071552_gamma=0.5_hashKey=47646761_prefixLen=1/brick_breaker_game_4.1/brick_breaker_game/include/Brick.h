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

#include <utility>

/**
 * @brief Represents a brick in the Pong game.
 * This class handles the brick's position and state.
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default position (0, 0).
   */
  Brick();

  /**
   * @brief Destroy the Brick object.
   */
  ~Brick();

  /**
   * @brief Destroy the brick.
   * @return bool True if the brick was successfully destroyed, false otherwise.
   */
  bool destroy();

  /**
   * @brief Get the current position of the brick.
   * @return std::pair<float, float> Current position of the brick.
   */
  std::pair<float, float> getPosition() const;

  /**
   * @brief Set the position of the brick.
   * @param x X coordinate of the new position.
   * @param y Y coordinate of the new position.
   */
  void setPosition(float x, float y);

  /**
   * @brief Check if the brick is destroyed.
   * @return bool True if the brick is destroyed, false otherwise.
   */
  bool isDestroyed() const;

 private:
  // Brick position
  std::pair<float, float> position_;
  
  // Brick width
  static constexpr float kWidth = 80.0f;
  
  // Brick height
  static constexpr float kHeight = 30.0f;
  
  // Brick state
  bool destroyed_;
};

#endif  // INCLUDE_BRICK_H_