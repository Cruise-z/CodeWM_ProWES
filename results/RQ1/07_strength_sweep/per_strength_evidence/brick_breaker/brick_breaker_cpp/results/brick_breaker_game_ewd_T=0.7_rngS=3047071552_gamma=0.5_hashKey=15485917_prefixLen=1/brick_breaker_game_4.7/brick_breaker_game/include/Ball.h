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
 private:
    double x_;         ///< X coordinate of the ball's center
    double y_;         ///< Y coordinate of the ball's center
    double velocity_x_;///< Horizontal velocity of the ball
    double velocity_y_;///< Vertical velocity of the ball
    double radius_;    ///< Radius of the ball

 public:
    /**
     * @brief Construct a new Ball object with default parameters
     * 
     * Creates a ball with default position at center (0, 0), zero velocity,
     * and a radius of 10 units.
     */
    Ball();

    /**
     * @brief Construct a new Ball object with custom parameters
     * 
     * @param x Initial X coordinate
     * @param y Initial Y coordinate
     * @param radius Ball radius
     * @param velocity_x Initial horizontal velocity
     * @param velocity_y Initial vertical velocity
     */
    Ball(double x, double y, double radius = 10.0, double velocity_x = 0.0, double velocity_y = 0.0);

    /**
     * @brief Move the ball according to its current velocity
     * 
     * Updates the ball's position based on its velocity. This method should
     * be called each frame to animate the ball's movement.
     * 
     * @return std::string Status message
     */
    std::string move();

    /**
     * @brief Get the current X position of the ball
     * 
     * @return double X coordinate
     */
    double getX() const;

    /**
     * @brief Get the current Y position of the ball
     * 
     * @return double Y coordinate
     */
    double getY() const;

    /**
     * @brief Get the ball's radius
     * 
     * @return double Radius value
     */
    double getRadius() const;

    /**
     * @brief Get the current horizontal velocity
     * 
     * @return double Horizontal velocity
     */
    double getVelocityX() const;

    /**
     * @brief Get the current vertical velocity
     * 
     * @return double Vertical velocity
     */
    double getVelocityY() const;

    /**
     * @brief Set the ball's position
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(double x, double y);

    /**
     * @brief Set the ball's velocity
     * 
     * @param velocity_x New horizontal velocity
     * @param velocity_y New vertical velocity
     */
    void setVelocity(double velocity_x, double velocity_y);

    /**
     * @brief Reverse the horizontal velocity (bounce off walls/paddle)
     * 
     */
    void reverseVelocityX();

    /**
     * @brief Reverse the vertical velocity (bounce off walls/bricks)
     * 
     */
    void reverseVelocityY();
};

#endif  // INCLUDE_BALL_H_