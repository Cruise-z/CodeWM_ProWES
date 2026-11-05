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
 * @brief Represents the ball in the Pong game
 * 
 * This class encapsulates the properties and behaviors of the game ball,
 * including its position, velocity, and movement logic.
 */
class Ball {
 public:
    /**
     * @brief Construct a new Ball object with default position and velocity
     * 
     * Initializes the ball at position (0, 0) with zero velocity.
     */
    Ball();

    /**
     * @brief Set the position of the ball
     * 
     * @param x The x-coordinate of the ball's position
     * @param y The y-coordinate of the ball's position
     */
    void setPosition(int x, int y);

    /**
     * @brief Get the current x-coordinate of the ball's position
     * 
     * @return int The x-coordinate of the ball's position
     */
    int getX() const;

    /**
     * @brief Get the current y-coordinate of the ball's position
     * 
     * @return int The y-coordinate of the ball's position
     */
    int getY() const;

    /**
     * @brief Move the ball according to its current velocity
     * 
     * Updates the ball's position based on its velocity. This method should be
     * called each frame to animate the ball's movement.
     * 
     * @return std::string Status message indicating the result of the move operation
     */
    std::string move();

 private:
    int x_;      ///< The x-coordinate of the ball's position
    int y_;      ///< The y-coordinate of the ball's position
    int vel_x_;  ///< The horizontal velocity of the ball
    int vel_y_;  ///< The vertical velocity of the ball
};

#endif  // INCLUDE_BALL_H_