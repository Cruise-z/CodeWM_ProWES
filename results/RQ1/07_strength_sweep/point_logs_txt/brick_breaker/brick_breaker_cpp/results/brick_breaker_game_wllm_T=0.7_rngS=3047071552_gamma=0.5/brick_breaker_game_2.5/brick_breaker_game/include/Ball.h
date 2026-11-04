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

/**
 * @brief Represents the ball in the game.
 * 
 * This class encapsulates the ball's position, velocity, and movement logic.
 */
class Ball {
 public:
  /**
   * @brief Constructs a new Ball object with default position and velocity.
   */
  Ball();

  /**
   * @brief Moves the ball according to its current velocity.
   * 
   * Updates the ball's position based on its x and y velocity components.
   */
  void move();

  /**
   * @brief Sets the ball's position.
   * 
   * @param x The new x coordinate
   * @param y The new y coordinate
   */
  void setPosition(int x, int y);

  /**
   * @brief Gets the ball's current x position.
   * 
   * @return The x coordinate of the ball
   */
  int getPositionX() const;

  /**
   * @brief Gets the ball's current y position.
   * 
   * @return The y coordinate of the ball
   */
  int getPositionY() const;

  /**
   * @brief Sets the ball's velocity.
   * 
   * @param dx The change in x position per move
   * @param dy The change in y position per move
   */
  void setVelocity(int dx, int dy);

  /**
   * @brief Gets the ball's current x velocity.
   * 
   * @return The x velocity of the ball
   */
  int getVelocityX() const;

  /**
   * @brief Gets the ball's current y velocity.
   * 
   * @return The y velocity of the ball
   */
  int getVelocityY() const;

 private:
  int x_;      /**< The x coordinate of the ball's position */
  int y_;      /**< The y coordinate of the ball's position */
  int dx_;     /**< The change in x position per move */
  int dy_;     /**< The change in y position per move */
};

#endif  // INCLUDE_BALL_H_