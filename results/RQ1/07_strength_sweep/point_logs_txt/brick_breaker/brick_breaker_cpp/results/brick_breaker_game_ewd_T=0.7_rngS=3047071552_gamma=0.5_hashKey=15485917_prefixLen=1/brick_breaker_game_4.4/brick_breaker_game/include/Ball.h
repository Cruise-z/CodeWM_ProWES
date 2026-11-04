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
 * This class manages the ball's position, velocity, and movement within the game world.
 */
class Ball {
 private:
    double x_;         ///< X coordinate of the ball's position
    double y_;         ///< Y coordinate of the ball's position
    double velocity_x_;///< X component of the ball's velocity
    double velocity_y_;///< Y component of the ball's velocity
    double radius_;    ///< Radius of the ball

 public:
    /**
     * @brief Constructs a new Ball object with default properties
     * 
     * Initializes the ball with default position (0, 0), zero velocity, and radius 10
     */
    Ball();

    /**
     * @brief Constructs a new Ball object with specified properties
     * 
     * @param x Initial x position
     * @param y Initial y position
     * @param radius Ball radius
     */
    Ball(double x, double y, double radius);

    /**
     * @brief Gets the current x position of the ball
     * 
     * @return double The x coordinate
     */
    double getX() const;

    /**
     * @brief Gets the current y position of the ball
     * 
     * @return double The y coordinate
     */
    double getY() const;

    /**
     * @brief Gets the current x velocity of the ball
     * 
     * @return double The x velocity
     */
    double getVelocityX() const;

    /**
     * @brief Gets the current y velocity of the ball
     * 
     * @return double The y velocity
     */
    double getVelocityY() const;

    /**
     * @brief Gets the radius of the ball
     * 
     * @return double The ball radius
     */
    double getRadius() const;

    /**
     * @brief Sets the position of the ball
     * 
     * @param x New x position
     * @param y New y position
     */
    void setPosition(double x, double y);

    /**
     * @brief Sets the velocity of the ball
     * 
     * @param velocity_x New x velocity
     * @param velocity_y New y velocity
     */
    void setVelocity(double velocity_x, double velocity_y);

    /**
     * @brief Moves the ball according to its current velocity
     * 
     * Updates the ball's position based on its velocity
     * 
     * @return std::string Status message indicating successful movement
     */
    std::string move();
};

#endif  // INCLUDE_BALL_H_