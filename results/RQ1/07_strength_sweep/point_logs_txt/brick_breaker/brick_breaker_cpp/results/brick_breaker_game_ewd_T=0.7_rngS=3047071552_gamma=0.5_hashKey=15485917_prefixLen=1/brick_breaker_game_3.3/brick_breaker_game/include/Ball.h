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
 * This class encapsulates the properties and behavior of the game ball,
 * including its position, velocity, and movement logic.
 */
class Ball {
 public:
    /**
     * @brief Constructs a new Ball object with default position and velocity
     * 
     * Default position is (0, 0) and default velocity is (5, 5).
     */
    Ball();

    /**
     * @brief Constructs a new Ball object with specified initial position and velocity
     * 
     * @param x Initial x-coordinate of the ball
     * @param y Initial y-coordinate of the ball
     * @param dx Initial horizontal velocity of the ball
     * @param dy Initial vertical velocity of the ball
     */
    Ball(float x, float y, float dx, float dy);

    /**
     * @brief Gets the current position of the ball
     * 
     * @return std::pair<float, float> The current (x, y) position of the ball
     */
    std::pair<float, float> getPosition() const;

    /**
     * @brief Sets the position of the ball
     * 
     * @param x New x-coordinate of the ball
     * @param y New y-coordinate of the ball
     */
    void setPosition(float x, float y);

    /**
     * @brief Gets the current velocity of the ball
     * 
     * @return std::pair<float, float> The current (dx, dy) velocity of the ball
     */
    std::pair<float, float> getVelocity() const;

    /**
     * @brief Sets the velocity of the ball
     * 
     * @param dx New horizontal velocity of the ball
     * @param dy New vertical velocity of the ball
     */
    void setVelocity(float dx, float dy);

    /**
     * @brief Moves the ball according to its current velocity
     * 
     * Updates the ball's position based on its current velocity.
     * This method should be called each frame to animate the ball movement.
     * 
     * @return void
     */
    void move();

 private:
    std::pair<float, float> position_;  ///< Current position of the ball (x, y)
    std::pair<float, float> velocity_;  ///< Current velocity of the ball (dx, dy)
};

#endif  // INCLUDE_BALL_H_