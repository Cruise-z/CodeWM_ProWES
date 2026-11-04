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

#include <utility>

/**
 * @brief Represents the ball in the Pong game
 * 
 * This class manages the ball's position, velocity, and movement logic.
 */
class Ball {
 private:
    double x_;          ///< X coordinate of the ball's center
    double y_;          ///< Y coordinate of the ball's center
    double velocity_x_; ///< Velocity in x direction
    double velocity_y_; ///< Velocity in y direction
    double radius_;     ///< Radius of the ball

 public:
    /**
     * @brief Construct a new Ball object with default parameters
     * 
     * Creates a ball with default position (0, 0), velocity (0, 0),
     * and radius 10.0.
     */
    Ball();

    /**
     * @brief Construct a new Ball object with custom parameters
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param velocity_x Initial velocity in x direction
     * @param velocity_y Initial velocity in y direction
     * @param radius Radius of the ball
     */
    Ball(double x, double y, double velocity_x, double velocity_y, double radius);

    /**
     * @brief Move the ball according to its current velocity
     * 
     * Updates the ball's position based on its velocity. This method
     * should be called each frame to animate the ball movement.
     * 
     * @return bool True if movement was successful, false otherwise
     */
    bool move();

    /**
     * @brief Get the current x coordinate of the ball
     * 
     * @return double The x coordinate
     */
    double getX() const;

    /**
     * @brief Get the current y coordinate of the ball
     * 
     * @return double The y coordinate
     */
    double getY() const;

    /**
     * @brief Get the radius of the ball
     * 
     * @return double The radius
     */
    double getRadius() const;

    /**
     * @brief Get the current velocity in x direction
     * 
     * @return double The velocity in x direction
     */
    double getVelocityX() const;

    /**
     * @brief Get the current velocity in y direction
     * 
     * @return double The velocity in y direction
     */
    double getVelocityY() const;

    /**
     * @brief Set the position of the ball
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void setPosition(double x, double y);

    /**
     * @brief Set the velocity of the ball
     * 
     * @param velocity_x New velocity in x direction
     * @param velocity_y New velocity in y direction
     */
    void setVelocity(double velocity_x, double velocity_y);

    /**
     * @brief Reverse the x velocity of the ball (bounce off walls)
     */
    void reverseXVelocity();

    /**
     * @brief Reverse the y velocity of the ball (bounce off walls/paddle)
     */
    void reverseYVelocity();
};

#endif  // INCLUDE_BALL_H_