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
 * This class handles the brick's position, state (destroyed or not), and related properties.
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default position (0, 0) and destroyed status false.
   */
  Brick();

  /**
   * @brief Destroy the Brick object.
   */
  ~Brick();

  /**
   * @brief Mark the brick as destroyed.
   * @return std::string Status message indicating the result of the destroy operation.
   */
  std::string destroy();

  /**
   * @brief Check if the brick is destroyed.
   * @return true if the brick is destroyed, false otherwise.
   */
  bool isDestroyed() const;

  /**
   * @brief Get the current position of the brick.
   * @return std::pair<float, float> The (x, y) coordinates of the brick.
   */
  std::pair<float, float> getPosition() const;

  /**
   * @brief Set the position of the brick.
   * @param x The new x-coordinate.
   * @param y The new y-coordinate.
   */
  void setPosition(float x, float y);

 private:
  // Brick properties
  std::pair<float, float> position_;
  float width_;
  float height_;
  bool destroyed_;
};

#endif  // INCLUDE_BRICK_H_