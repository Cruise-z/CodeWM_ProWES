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

#ifndef INCLUDE_BALL_H_
#define INCLUDE_BALL_H_

#include <string>

/**
 * @brief Ball entity class
 * 
 * This class represents the ball in the game, handling its position,
 * movement, and related properties.
 */
class Ball {
 public:
  /**
   * @brief Construct a new Ball object
   */
  Ball();

  /**
   * @brief Destroy the Ball object
   */
  ~Ball();

  /**
   * @brief Move the ball according to its current velocity
   * 
   * This method updates the ball's position based on its velocity
   * and handles boundary collisions.
   * 
   * @return std::string Status message indicating movement result
   */
  std::string move();

  /**
   * @brief Set the ball's position
   * 
   * @param x X coordinate
   * @param y Y coordinate
   */
  void setPosition(int x, int y);

  /**
   * @brief Get the ball's current X position
   * 
   * @return int X coordinate
   */
  int getX() const;

  /**
   * @brief Get the ball's current Y position
   * 
   * @return int Y coordinate
   */
  int getY() const;

 private:
  // Ball properties
  int x_;
  int y_;
  int velocity_x_;
  int velocity_y_;
};

#endif  // INCLUDE_BALL_H_