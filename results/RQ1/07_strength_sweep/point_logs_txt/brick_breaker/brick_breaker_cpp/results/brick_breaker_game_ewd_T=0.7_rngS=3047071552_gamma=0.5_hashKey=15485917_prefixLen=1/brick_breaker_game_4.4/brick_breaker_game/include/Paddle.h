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
 * @brief Represents the paddle in the Pong game
 * 
 * This class manages the paddle's position, dimensions, and movement within the game world.
 */
class Paddle {
 private:
    double x_;         ///< X coordinate of the paddle's position
    double y_;         ///< Y coordinate of the paddle's position
    double width_;     ///< Width of the paddle
    double height_;    ///< Height of the paddle
    double velocity_;  ///< Velocity of the paddle movement

 public:
    /**
     * @brief Constructs a new Paddle object with default properties
     * 
     * Initializes the paddle with default position (0, 0), size (100, 20), and velocity 5
     */
    Paddle();

    /**
     * @brief Constructs a new Paddle object with specified properties
     * 
     * @param x Initial x position
     * @param y Initial y position
     * @param width Paddle width
     * @param height Paddle height
     * @param velocity Paddle movement velocity
     */
    Paddle(double x, double y, double width, double height, double velocity);

    /**
     * @brief Gets the current x position of the paddle
     * 
     * @return double The x coordinate
     */
    double getX() const;

    /**
     * @brief Gets the current y position of the paddle
     * 
     * @return double The y coordinate
     */
    double getY() const;

    /**
     * @brief Gets the width of the paddle
     * 
     * @return double The paddle width
     */
    double getWidth() const;

    /**
     * @brief Gets the height of the paddle
     * 
     * @return double The paddle height
     */
    double getHeight() const;

    /**
     * @brief Gets the movement velocity of the paddle
     * 
     * @return double The paddle velocity
     */
    double getVelocity() const;

    /**
     * @brief Sets the position of the paddle
     * 
     * @param x New x position
     * @param y New y position
     */
    void setPosition(double x, double y);

    /**
     * @brief Sets the velocity of the paddle
     * 
     * @param velocity New velocity
     */
    void setVelocity(double velocity);

    /**
     * @brief Moves the paddle left
     * 
     * Updates the paddle's x position to move it left based on its velocity
     * 
     * @return std::string Status message indicating successful movement
     */
    std::string moveLeft();

    /**
     * @brief Moves the paddle right
     * 
     * Updates the paddle's x position to move it right based on its velocity
     * 
     * @return std::string Status message indicating successful movement
     */
    std::string moveRight();
};

#endif  // INCLUDE_PADDLE_H_