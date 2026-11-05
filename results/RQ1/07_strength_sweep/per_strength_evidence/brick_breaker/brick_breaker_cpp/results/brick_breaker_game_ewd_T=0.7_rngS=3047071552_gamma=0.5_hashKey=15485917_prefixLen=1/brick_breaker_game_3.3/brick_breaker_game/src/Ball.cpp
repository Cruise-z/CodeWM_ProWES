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
 * Default position is (0, 0) and default velocity is (5, 5).
 */
Ball::Ball() : position_(0.0f, 0.0f), velocity_(5.0f, 5.0f) {}

/**
 * @brief Constructs a new Ball object with specified initial position and velocity
 * 
 * @param x Initial x-coordinate of the ball
 * @param y Initial y-coordinate of the ball
 * @param dx Initial horizontal velocity of the ball
 * @param dy Initial vertical velocity of the ball
 */
Ball::Ball(float x, float y, float dx, float dy) 
    : position_(x, y), velocity_(dx, dy) {}

/**
 * @brief Gets the current position of the ball
 * 
 * @return std::pair<float, float> The current (x, y) position of the ball
 */
std::pair<float, float> Ball::getPosition() const {
    return position_;
}

/**
 * @brief Sets the position of the ball
 * 
 * @param x New x-coordinate of the ball
 * @param y New y-coordinate of the ball
 */
void Ball::setPosition(float x, float y) {
    position_ = std::make_pair(x, y);
}

/**
 * @brief Gets the current velocity of the ball
 * 
 * @return std::pair<float, float> The current (dx, dy) velocity of the ball
 */
std::pair<float, float> Ball::getVelocity() const {
    return velocity_;
}

/**
 * @brief Sets the velocity of the ball
 * 
 * @param dx New horizontal velocity of the ball
 * @param dy New vertical velocity of the ball
 */
void Ball::setVelocity(float dx, float dy) {
    velocity_ = std::make_pair(dx, dy);
}

/**
 * @brief Moves the ball according to its current velocity
 * 
 * Updates the ball's position based on its current velocity.
 * This method should be called each frame to animate the ball movement.
 * 
 * @return void
 */
void Ball::move() {
    position_ = std::make_pair(position_.first + velocity_.first,
                              position_.second + velocity_.second);
}