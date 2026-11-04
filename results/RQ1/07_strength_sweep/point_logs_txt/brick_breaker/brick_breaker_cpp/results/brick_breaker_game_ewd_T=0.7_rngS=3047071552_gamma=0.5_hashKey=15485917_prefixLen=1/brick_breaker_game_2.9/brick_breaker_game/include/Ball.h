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
     * @brief Construct a new Ball object with default position and velocity
     * 
     * Default position is (0, 0) and default velocity is (5, 5).
     */
    Ball();

    /**
     * @brief Construct a new Ball object with specified position and velocity
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx Velocity in x direction
     * @param dy Velocity in y direction
     */
    Ball(float x, float y, float dx, float dy);

    /**
     * @brief Move the ball according to its current velocity
     * 
     * Updates the ball's position based on its velocity.
     * 
     * @return std::string Status message indicating the result of the move operation
     */
    std::string move();

    /**
     * @brief Get the current x position of the ball
     * 
     * @return float Current x coordinate
     */
    float getX() const;

    /**
     * @brief Get the current y position of the ball
     * 
     * @return float Current y coordinate
     */
    float getY() const;

    /**
     * @brief Get the current x velocity of the ball
     * 
     * @return float Current velocity in x direction
     */
    float getDx() const;

    /**
     * @brief Get the current y velocity of the ball
     * 
     * @return float Current velocity in y direction
     */
    float getDy() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Set the velocity of the ball
     * 
     * @param dx New velocity in x direction
     * @param dy New velocity in y direction
     */
    void setVelocity(float dx, float dy);

 private:
    float x_;      ///< Current x position
    float y_;      ///< Current y position
    float dx_;     ///< Velocity in x direction
    float dy_;     ///< Velocity in y direction
};

#endif  // INCLUDE_BALL_H_