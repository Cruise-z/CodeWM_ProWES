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
 * @brief Represents the paddle entity in the game.
 */
class Paddle {
 public:
  /**
   * @brief Constructs a new Paddle object with default position.
   */
  Paddle();

  /**
   * @brief Sets the position of the paddle.
   * 
   * @param x The x-coordinate of the paddle's position.
   * @param y The y-coordinate of the paddle's position.
   */
  void setPosition(float x, float y);

  /**
   * @brief Gets the current position of the paddle.
   * 
   * @param x Pointer to store the x-coordinate.
   * @param y Pointer to store the y-coordinate.
   */
  void getPosition(float* x, float* y) const;

  /**
   * @brief Sets the velocity of the paddle.
   * 
   * @param dx The change in x-coordinate per frame.
   */
  void setVelocity(float dx);

  /**
   * @brief Gets the current velocity of the paddle.
   * 
   * @param dx Pointer to store the change in x-coordinate per frame.
   */
  void getVelocity(float* dx) const;

  /**
   * @brief Updates the paddle's position based on its velocity.
   */
  void move();

 private:
  float x_;      /**< The x-coordinate of the paddle's position. */
  float y_;      /**< The y-coordinate of the paddle's position. */
  float dx_;     /**< The change in x-coordinate per frame. */
};

#endif  // INCLUDE_PADDLE_H_