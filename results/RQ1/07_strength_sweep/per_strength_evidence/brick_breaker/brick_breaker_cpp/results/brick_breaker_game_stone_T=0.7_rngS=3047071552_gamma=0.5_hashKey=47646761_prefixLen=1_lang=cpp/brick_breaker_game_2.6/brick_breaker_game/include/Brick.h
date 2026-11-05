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

/**
 * @brief Represents a brick in the game.
 * 
 * This class encapsulates the state and behavior of a brick,
 * including its position and destruction status.
 */
class Brick {
 public:
  /**
   * @brief Construct a new Brick object with default position and active state.
   */
  Brick();

  /**
   * @brief Set the position of the brick.
   * 
   * @param x The x-coordinate of the brick's position.
   * @param y The y-coordinate of the brick's position.
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the x-coordinate of the brick's position.
   * 
   * @return int The x-coordinate.
   */
  int getPositionX() const;

  /**
   * @brief Get the y-coordinate of the brick's position.
   * 
   * @return int The y-coordinate.
   */
  int getPositionY() const;

  /**
   * @brief Check if the brick is destroyed.
   * 
   * @return bool True if the brick is destroyed, false otherwise.
   */
  bool isDestroyed() const;

  /**
   * @brief Destroy the brick.
   * 
   * @return bool True if the brick was successfully destroyed, false if already destroyed.
   */
  bool destroy();

 private:
  int x_;           ///< The x-coordinate of the brick's position.
  int y_;           ///< The y-coordinate of the brick's position.
  bool destroyed_;  ///< Flag indicating if the brick has been destroyed.
};

#endif  // INCLUDE_BRICK_H_