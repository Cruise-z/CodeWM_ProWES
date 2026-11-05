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

#include "Ball.h"

/**
 * @brief Constructs a new Ball object with default position and velocity
 * 
 * Initializes the ball at the center of the screen with zero velocity.
 */
Ball::Ball() : x_(400), y_(300), dx_(0), dy_(0) {}

/**
 * @brief Moves the ball according to its current velocity
 * 
 * Updates the ball's position based on its x and y velocity components.
 * This method should be called each frame to animate the ball's movement.
 * 
 * @return std::string Status message indicating the result of the move operation
 */
std::string Ball::move() {
    x_ += dx_;
    y_ += dy_;
    return "Ball moved successfully";
}

/**
 * @brief Sets the position of the ball
 * 
 * @param x X coordinate of the ball's new position
 * @param y Y coordinate of the ball's new position
 */
void Ball::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Gets the current X position of the ball
 * 
 * @return int The X coordinate of the ball's position
 */
int Ball::getX() const {
    return x_;
}

/**
 * @brief Gets the current Y position of the ball
 * 
 * @return int The Y coordinate of the ball's position
 */
int Ball::getY() const {
    return y_;
}

/**
 * @brief Sets the velocity of the ball
 * 
 * @param dx Change in X position per frame
 * @param dy Change in Y position per frame
 */
void Ball::setVelocity(int dx, int dy) {
    dx_ = dx;
    dy_ = dy;
}

/**
 * @brief Gets the current X velocity of the ball
 * 
 * @return int The X velocity component
 */
int Ball::getDx() const {
    return dx_;
}

/**
 * @brief Gets the current Y velocity of the ball
 * 
 * @return int The Y velocity component
 */
int Ball::getDy() const {
    return dy_;
}