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

#ifndef INCLUDE_COLLISION_H_
#define INCLUDE_COLLISION_H_

#include "Ball.h"
#include "Brick.h"
#include "Paddle.h"

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game objects
 * and determine appropriate responses such as bouncing or destroying bricks.
 */
class Collision {
 public:
    /**
     * @brief Detect collision between ball and brick
     * 
     * Checks if the ball has collided with a brick by comparing their positions
     * and dimensions. A collision occurs when the ball intersects with the brick.
     * 
     * @param ball The ball object to check collision for
     * @param brick The brick object to check collision with
     * @return bool True if collision occurred, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;

    /**
     * @brief Detect collision between ball and paddle
     * 
     * Checks if the ball has collided with the paddle. This typically happens
     * when the ball hits the paddle's surface and should bounce off.
     * 
     * @param ball The ball object to check collision for
     * @param paddle The paddle object to check collision with
     * @return bool True if collision occurred, false otherwise
     */
    bool detect(const Ball& ball, const Paddle& paddle) const;

    /**
     * @brief Detect collision between ball and walls
     * 
     * Checks if the ball has collided with the boundaries of the game area.
     * This typically results in the ball bouncing off the wall.
     * 
     * @param ball The ball object to check collision for
     * @param window_width Width of the game window
     * @param window_height Height of the game window
     * @return bool True if collision with wall occurred, false otherwise
     */
    bool detect(const Ball& ball, double window_width, double window_height) const;
};

#endif  // INCLUDE_COLLISION_H_