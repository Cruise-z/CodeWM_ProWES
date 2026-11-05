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
 * This class manages the ball's position, velocity, and movement logic.
 */
class Ball {
 public:
    /**
     * @brief Constructs a new Ball object with default position and velocity
     * 
     * Initializes the ball at position (0, 0) with zero velocity.
     */
    Ball();

    /**
     * @brief Sets the position of the ball
     * 
     * @param x X coordinate of the ball's position
     * @param y Y coordinate of the ball's position
     */
    void setPosition(int x, int y);

    /**
     * @brief Gets the current X position of the ball
     * 
     * @return int X coordinate of the ball's position
     */
    int getX() const;

    /**
     * @brief Gets the current Y position of the ball
     * 
     * @return int Y coordinate of the ball's position
     */
    int getY() const;

    /**
     * @brief Moves the ball according to its current velocity
     * 
     * Updates the ball's position based on its velocity vector.
     * 
     * @return std::string Status message indicating successful movement
     */
    std::string move();

 private:
    int x_;      ///< X coordinate of the ball's position
    int y_;      ///< Y coordinate of the ball's position
    int vel_x_;  ///< X component of the ball's velocity
    int vel_y_;  ///< Y component of the ball's velocity
};

#endif  // INCLUDE_BALL_H_