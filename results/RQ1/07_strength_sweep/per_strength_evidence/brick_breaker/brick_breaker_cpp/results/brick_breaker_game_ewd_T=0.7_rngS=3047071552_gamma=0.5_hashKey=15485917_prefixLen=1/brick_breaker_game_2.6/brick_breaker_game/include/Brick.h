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
 * @brief Represents a brick entity in the game
 * 
 * The Brick class manages the state and properties of a game brick.
 * It provides methods for checking if the brick is destroyed and for
 * marking the brick as destroyed.
 */
class Brick {
 private:
    float x_;      ///< X coordinate of the brick's position
    float y_;      ///< Y coordinate of the brick's position
    float width_;  ///< Width of the brick
    float height_; ///< Height of the brick
    bool destroyed_; ///< Flag indicating if the brick is destroyed

 public:
    /**
     * @brief Constructs a new Brick object with default properties
     * 
     * Initializes the brick at position (0, 0) with default dimensions
     * and sets it as not destroyed.
     */
    Brick();

    /**
     * @brief Gets the current X position of the brick
     * 
     * @return float The X coordinate of the brick's position
     */
    float getX() const;

    /**
     * @brief Gets the current Y position of the brick
     * 
     * @return float The Y coordinate of the brick's position
     */
    float getY() const;

    /**
     * @brief Gets the width of the brick
     * 
     * @return float The width of the brick
     */
    float getWidth() const;

    /**
     * @brief Gets the height of the brick
     * 
     * @return float The height of the brick
     */
    float getHeight() const;

    /**
     * @brief Sets the position of the brick
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void setPosition(float x, float y);

    /**
     * @brief Checks if the brick is destroyed
     * 
     * @return bool True if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Marks the brick as destroyed
     * 
     * This method sets the destroyed flag to true, indicating that the brick
     * has been hit and should no longer be active in the game.
     * 
     * @return std::string Status message indicating successful destruction
     */
    std::string destroy();
};

#endif  // INCLUDE_BRICK_H_