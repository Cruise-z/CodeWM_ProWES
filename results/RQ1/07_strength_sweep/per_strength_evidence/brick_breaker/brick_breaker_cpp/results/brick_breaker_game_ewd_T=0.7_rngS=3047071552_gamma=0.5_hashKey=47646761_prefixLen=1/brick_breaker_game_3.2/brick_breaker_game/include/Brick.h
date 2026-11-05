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
 * @brief Represents a brick in the Pong game
 * 
 * This class handles the brick's position, state, and related properties
 * within the game environment. A brick can be destroyed when hit by the ball.
 */
class Brick {
 private:
  std::pair<float, float> position_;  ///< Current position of the brick (x, y)
  float width_;                       ///< Width of the brick
  float height_;                      ///< Height of the brick
  bool destroyed_;                    ///< State indicating if the brick is destroyed

 public:
  /**
   * @brief Construct a new Brick object with default size and position
   * 
   * Initializes the brick at position (0, 0) with default dimensions
   * and sets the destroyed state to false
   */
  Brick();

  /**
   * @brief Destroy the Brick object
   * 
   * Default destructor
   */
  ~Brick() = default;

  /**
   * @brief Get the current position of the brick
   * 
   * @return std::pair<float, float> Position as (x, y) coordinates
   */
  std::pair<float, float> getPosition() const;

  /**
   * @brief Set the position of the brick
   * 
   * @param x New x coordinate
   * @param y New y coordinate
   */
  void setPosition(float x, float y);

  /**
   * @brief Get the width of the brick
   * 
   * @return float Width of the brick
   */
  float getWidth() const;

  /**
   * @brief Get the height of the brick
   * 
   * @return float Height of the brick
   */
  float getHeight() const;

  /**
   * @brief Check if the brick is destroyed
   * 
   * @return true if the brick is destroyed
   * @return false if the brick is intact
   */
  bool isDestroyed() const;

  /**
   * @brief Mark the brick as destroyed
   * 
   * Sets the destroyed state to true
   */
  void destroy();
};

#endif  // INCLUDE_BRICK_H_