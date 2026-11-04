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
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default position.
   */
  Brick();

  /**
   * @brief Destroy the brick.
   * 
   * @return std::string Status message indicating successful destruction.
   */
  std::string destroy();

  /**
   * @brief Get the current position of the brick.
   * 
   * @return std::pair<float, float> The x and y coordinates of the brick.
   */
  std::pair<float, float> getPosition() const;

  /**
   * @brief Set the position of the brick.
   * 
   * @param x The x coordinate.
   * @param y The y coordinate.
   */
  void setPosition(float x, float y);

  /**
   * @brief Check if the brick is destroyed.
   * 
   * @return true if the brick is destroyed.
   * @return false if the brick is active.
   */
  bool isDestroyed() const;

 private:
  std::pair<float, float> position_;  ///< The current position of the brick.
  bool destroyed_;                    ///< Flag indicating if the brick is destroyed.
};

#endif  // INCLUDE_BRICK_H_