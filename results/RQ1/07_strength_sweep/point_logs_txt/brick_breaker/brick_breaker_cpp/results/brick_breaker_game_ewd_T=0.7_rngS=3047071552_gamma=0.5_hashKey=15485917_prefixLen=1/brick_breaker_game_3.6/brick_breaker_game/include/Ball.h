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
 private:
    double x_;          ///< X coordinate of the ball's center
    double y_;          ///< Y coordinate of the ball's center
    double velocity_x_; ///< Velocity in x direction
    double velocity_y_; ///< Velocity in y direction
    double radius_;     ///< Radius of the ball

 public:
    /**
     * @brief Constructs a new Ball object with default properties
     * 
     * Initializes the ball with default position (0, 0), zero velocity,
     * and a radius of 10.0.
     */
    Ball();

    /**
     * @brief Constructs a new Ball object with custom properties
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param velocity_x Initial velocity in x direction
     * @param velocity_y Initial velocity in y direction
     * @param radius Radius of the ball
     */
    Ball(double x, double y, double velocity_x, double velocity_y, double radius);

    /**
     * @brief Gets the current x coordinate of the ball
     * 
     * @return double The x coordinate
     */
    double getX() const;

    /**
     * @brief Gets the current y coordinate of the ball
     * 
     * @return double The y coordinate
     */
    double getY() const;

    /**
     * @brief Gets the current velocity in x direction
     * 
     * @return double The velocity in x direction
     */
    double getVelocityX() const;

    /**
     * @brief Gets the current velocity in y direction
     * 
     * @return double The velocity in y direction
     */
    double getVelocityY() const;

    /**
     * @brief Gets the radius of the ball
     * 
     * @return double The radius
     */
    double getRadius() const;

    /**
     * @brief Sets the position of the ball
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void setPosition(double x, double y);

    /**
     * @brief Sets the velocity of the ball
     * 
     * @param velocity_x New velocity in x direction
     * @param velocity_y New velocity in y direction
     */
    void setVelocity(double velocity_x, double velocity_y);

    /**
     * @brief Moves the ball according to its current velocity
     * 
     * Updates the ball's position based on its current velocity.
     * 
     * @return std::string Status message indicating successful movement
     */
    std::string move();
};

#endif  // INCLUDE_BALL_H_