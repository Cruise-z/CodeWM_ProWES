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
 * The Brick class manages the state and properties of a brick in the game.
 * It provides methods for checking if the brick is destroyed and for destroying
 * the brick when hit by the ball.
 */
class Brick {
 public:
    /**
     * @brief Constructs a new Brick object with default position and state
     * 
     * Initializes the brick at position (0, 0) and sets it as active (not destroyed).
     */
    Brick();

    /**
     * @brief Checks if the brick has been destroyed
     * 
     * @return bool True if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Destroys the brick
     * 
     * Marks the brick as destroyed. This method should be called when the brick
     * is hit by the ball.
     * 
     * @return std::string Status message indicating result of destruction operation
     */
    std::string destroy();

    /**
     * @brief Gets the current x-coordinate of the brick's position
     * 
     * @return float The x-coordinate of the brick's position
     */
    float getX() const;

    /**
     * @brief Gets the current y-coordinate of the brick's position
     * 
     * @return float The y-coordinate of the brick's position
     */
    float getY() const;

    /**
     * @brief Sets the brick's position to the specified coordinates
     * 
     * @param x The new x-coordinate for the brick
     * @param y The new y-coordinate for the brick
     */
    void setPosition(float x, float y);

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

 private:
    float x_;         ///< Current x-coordinate of the brick's position
    float y_;         ///< Current y-coordinate of the brick's position
    float width_;     ///< Width of the brick
    float height_;    ///< Height of the brick
    bool destroyed_;  ///< Flag indicating if the brick is destroyed
};

#endif  // INCLUDE_BRICK_H_