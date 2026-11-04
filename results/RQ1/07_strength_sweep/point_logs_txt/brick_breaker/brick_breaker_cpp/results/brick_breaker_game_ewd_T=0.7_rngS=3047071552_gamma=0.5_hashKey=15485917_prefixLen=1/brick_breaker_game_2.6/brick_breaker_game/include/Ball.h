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
 * @brief Represents the ball entity in the game
 * 
 * The Ball class manages the position, movement, and state of the game ball.
 * It provides methods for updating the ball's position based on its velocity
 * and for resetting its position.
 */
class Ball {
 private:
    float x_;      ///< X coordinate of the ball's position
    float y_;      ///< Y coordinate of the ball's position
    float dx_;     ///< X component of the ball's velocity
    float dy_;     ///< Y component of the ball's velocity
    float speed_;  ///< Speed of the ball movement

 public:
    /**
     * @brief Constructs a new Ball object with default properties
     * 
     * Initializes the ball at position (0, 0) with zero velocity and default speed.
     */
    Ball();

    /**
     * @brief Gets the current X position of the ball
     * 
     * @return float The X coordinate of the ball's position
     */
    float getX() const;

    /**
     * @brief Gets the current Y position of the ball
     * 
     * @return float The Y coordinate of the ball's position
     */
    float getY() const;

    /**
     * @brief Sets the position of the ball
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Gets the X component of the ball's velocity
     * 
     * @return float The X velocity component
     */
    float getDx() const;

    /**
     * @brief Gets the Y component of the ball's velocity
     * 
     * @return float The Y velocity component
     */
    float getDy() const;

    /**
     * @brief Sets the velocity of the ball
     * 
     * @param dx New X velocity component
     * @param dy New Y velocity component
     */
    void setVelocity(float dx, float dy);

    /**
     * @brief Moves the ball according to its current velocity
     * 
     * Updates the ball's position based on its current velocity and speed.
     * 
     * @return std::string Status message indicating successful movement
     */
    std::string move();
};

#endif  // INCLUDE_BALL_H_