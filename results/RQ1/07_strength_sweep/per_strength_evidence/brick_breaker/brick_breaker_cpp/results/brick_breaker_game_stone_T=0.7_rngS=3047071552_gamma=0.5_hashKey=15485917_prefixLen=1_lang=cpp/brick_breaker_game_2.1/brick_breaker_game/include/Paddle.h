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

/**
 * @brief Paddle class represents the player-controlled paddle entity.
 * 
 * This class encapsulates the properties and behaviors of the paddle in the Pong game,
 * including its position and movement logic.
 */
class Paddle {
 public:
  /**
   * @brief Construct a new Paddle object with default position.
   * 
   * Initializes the paddle at position (0, 0).
   */
  Paddle();

  /**
   * @brief Destroy the Paddle object.
   */
  ~Paddle();

  /**
   * @brief Get the current x-coordinate of the paddle.
   * 
   * @return int The x-coordinate of the paddle's position.
   */
  int getX() const;

  /**
   * @brief Get the current y-coordinate of the paddle.
   * 
   * @return int The y-coordinate of the paddle's position.
   */
  int getY() const;

  /**
   * @brief Set the position of the paddle.
   * 
   * @param x The new x-coordinate.
   * @param y The new y-coordinate.
   */
  void setPosition(int x, int y);

  /**
   * @brief Move the paddle to the right.
   * 
   * Updates the paddle's x-coordinate to move it right by a fixed amount.
   */
  void moveRight();

  /**
   * @brief Move the paddle to the left.
   * 
   * Updates the paddle's x-coordinate to move it left by a fixed amount.
   */
  void moveLeft();

 private:
  int x_;      ///< Current x-coordinate of the paddle
  int y_;      ///< Current y-coordinate of the paddle
  static constexpr int kMoveStep = 10;  ///< Fixed amount to move paddle per step
};

#endif  // INCLUDE_PADDLE_H_