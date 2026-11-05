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
 * 
 * This class encapsulates the properties and behaviors of the paddle,
 * including its position and movement.
 */
class Paddle {
 public:
  /**
   * @brief Constructs a new Paddle object with default position.
   */
  Paddle();

  /**
   * @brief Moves the paddle to the left.
   * 
   * This method updates the paddle's x-coordinate to move it leftward.
   */
  void moveLeft();

  /**
   * @brief Moves the paddle to the right.
   * 
   * This method updates the paddle's x-coordinate to move it rightward.
   */
  void moveRight();

  /**
   * @brief Sets the position of the paddle.
   * 
   * @param x The x-coordinate of the paddle's position.
   * @param y The y-coordinate of the paddle's position.
   */
  void setPosition(int x, int y);

  /**
   * @brief Gets the current x-coordinate of the paddle's position.
   * 
   * @return The x-coordinate of the paddle's position.
   */
  int getPositionX() const;

  /**
   * @brief Gets the current y-coordinate of the paddle's position.
   * 
   * @return The y-coordinate of the paddle's position.
   */
  int getPositionY() const;

 private:
  int x_; /**< The x-coordinate of the paddle's position */
  int y_; /**< The y-coordinate of the paddle's position */
  static constexpr int kWidth_ = 80;   /**< The width of the paddle */
  static constexpr int kHeight_ = 10;  /**< The height of the paddle */
};

#endif  // INCLUDE_PADDLE_H_