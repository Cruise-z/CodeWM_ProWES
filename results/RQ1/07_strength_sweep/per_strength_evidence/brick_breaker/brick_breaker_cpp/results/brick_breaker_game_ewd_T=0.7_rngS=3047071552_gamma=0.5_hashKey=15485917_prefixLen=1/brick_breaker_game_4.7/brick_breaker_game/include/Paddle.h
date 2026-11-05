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

#include <string>

/**
 * @brief Represents the player's paddle in the Pong game
 * 
 * This class encapsulates the properties and behaviors of the player's paddle,
 * including its position, dimensions, and movement logic.
 */
class Paddle {
 private:
    double x_;         ///< X coordinate of the paddle's top-left corner
    double y_;         ///< Y coordinate of the paddle's top-left corner
    double width_;     ///< Width of the paddle
    double height_;    ///< Height of the paddle
    double velocity_;  ///< Movement speed of the paddle

 public:
    /**
     * @brief Construct a new Paddle object with default parameters
     * 
     * Creates a paddle with default position at (0, 0), width of 100 units,
     * height of 20 units, and velocity of 5 units per move.
     */
    Paddle();

    /**
     * @brief Construct a new Paddle object with custom parameters
     * 
     * @param x Initial X coordinate of the top-left corner
     * @param y Initial Y coordinate of the top-left corner
     * @param width Paddle width
     * @param height Paddle height
     * @param velocity Paddle movement speed
     */
    Paddle(double x, double y, double width = 100.0, double height = 20.0, double velocity = 5.0);

    /**
     * @brief Move the paddle left
     * 
     * Updates the paddle's position to move it leftward by its velocity amount.
     * This method should be called each frame when left key is pressed.
     * 
     * @return std::string Status message
     */
    std::string moveLeft();

    /**
     * @brief Move the paddle right
     * 
     * Updates the paddle's position to move it rightward by its velocity amount.
     * This method should be called each frame when right key is pressed.
     * 
     * @return std::string Status message
     */
    std::string moveRight();

    /**
     * @brief Get the current X position of the paddle
     * 
     * @return double X coordinate of the top-left corner
     */
    double getX() const;

    /**
     * @brief Get the current Y position of the paddle
     * 
     * @return double Y coordinate of the top-left corner
     */
    double getY() const;

    /**
     * @brief Get the paddle's width
     * 
     * @return double Width value
     */
    double getWidth() const;

    /**
     * @brief Get the paddle's height
     * 
     * @return double Height value
     */
    double getHeight() const;

    /**
     * @brief Get the paddle's movement velocity
     * 
     * @return double Velocity value
     */
    double getVelocity() const;

    /**
     * @brief Set the paddle's position
     * 
     * @param x New X coordinate of the top-left corner
     * @param y New Y coordinate of the top-left corner
     */
    void setPosition(double x, double y);
};

#endif  // INCLUDE_PADDLE_H_