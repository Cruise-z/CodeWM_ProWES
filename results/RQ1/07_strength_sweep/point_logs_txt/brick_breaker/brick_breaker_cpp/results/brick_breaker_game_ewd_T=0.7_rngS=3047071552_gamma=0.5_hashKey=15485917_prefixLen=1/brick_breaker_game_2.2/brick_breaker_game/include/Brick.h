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

#ifndef INCLUDE_BRICK_H_
#define INCLUDE_BRICK_H_

#include <string>

/**
 * @brief Represents a brick in the Pong game
 * 
 * This class manages the brick's position and state (whether it's destroyed or not).
 */
class Brick {
 public:
    /**
     * @brief Constructs a new Brick object with default position and intact state
     * 
     * Initializes the brick at position (0, 0) and marks it as intact.
     */
    Brick();

    /**
     * @brief Sets the position of the brick
     * 
     * @param x X coordinate of the brick's position
     * @param y Y coordinate of the brick's position
     */
    void setPosition(int x, int y);

    /**
     * @brief Gets the current X position of the brick
     * 
     * @return int X coordinate of the brick's position
     */
    int getX() const;

    /**
     * @brief Gets the current Y position of the brick
     * 
     * @return int Y coordinate of the brick's position
     */
    int getY() const;

    /**
     * @brief Checks if the brick is destroyed
     * 
     * @return bool True if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Destroys the brick
     * 
     * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
     * 
     * @return std::string Status message indicating successful destruction
     */
    std::string destroy();

 private:
    int x_;           ///< X coordinate of the brick's position
    int y_;           ///< Y coordinate of the brick's position
    bool destroyed_;  ///< Flag indicating whether the brick is destroyed
};

#endif  // INCLUDE_BRICK_H_