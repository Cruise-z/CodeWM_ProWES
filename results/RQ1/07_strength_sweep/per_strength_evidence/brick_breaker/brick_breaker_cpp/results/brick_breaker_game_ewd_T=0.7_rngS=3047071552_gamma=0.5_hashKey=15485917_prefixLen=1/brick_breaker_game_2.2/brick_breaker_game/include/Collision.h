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

/**
 * @brief Handles collision detection and response logic
 * 
 * This class provides methods to detect collisions between game objects
 * and determine appropriate responses.
 */
class Collision {
 public:
    /**
     * @brief Detects collision between ball and brick
     * 
     * Checks if the ball has collided with the brick based on their positions.
     * A collision is detected when the distance between the centers of the
     * ball and brick is less than or equal to the sum of their radii.
     * 
     * @param ball The ball object to check collision with
     * @param brick The brick object to check collision with
     * @return bool True if collision is detected, false otherwise
     */
    bool detect(const Ball& ball, const Brick& brick) const;
};

#endif  // INCLUDE_COLLISION_H_