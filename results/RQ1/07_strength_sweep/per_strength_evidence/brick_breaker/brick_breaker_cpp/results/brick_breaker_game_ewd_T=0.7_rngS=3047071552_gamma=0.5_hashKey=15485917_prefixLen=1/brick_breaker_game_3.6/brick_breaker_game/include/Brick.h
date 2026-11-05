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
 * This class manages the brick's position, size, and state (whether it's destroyed or not).
 */
class Brick {
 private:
    double x_;          ///< X coordinate of the brick's top-left corner
    double y_;          ///< Y coordinate of the brick's top-left corner
    double width_;      ///< Width of the brick
    double height_;     ///< Height of the brick
    bool destroyed_;    ///< Whether the brick has been destroyed

 public:
    /**
     * @brief Constructs a new Brick object with default properties
     * 
     * Initializes the brick with default position (0, 0), size (50, 20),
     * and sets it as not destroyed.
     */
    Brick();

    /**
     * @brief Constructs a new Brick object with custom properties
     * 
     * @param x Initial x coordinate of the top-left corner
     * @param y Initial y coordinate of the top-left corner
     * @param width Width of the brick
     * @param height Height of the brick
     */
    Brick(double x, double y, double width, double height);

    /**
     * @brief Gets the current x coordinate of the brick
     * 
     * @return double The x coordinate
     */
    double getX() const;

    /**
     * @brief Gets the current y coordinate of the brick
     * 
     * @return double The y coordinate
     */
    double getY() const;

    /**
     * @brief Gets the width of the brick
     * 
     * @return double The width
     */
    double getWidth() const;

    /**
     * @brief Gets the height of the brick
     * 
     * @return double The height
     */
    double getHeight() const;

    /**
     * @brief Checks if the brick has been destroyed
     * 
     * @return bool True if the brick is destroyed, false otherwise
     */
    bool isDestroyed() const;

    /**
     * @brief Sets the position of the brick
     * 
     * @param x New x coordinate of the top-left corner
     * @param y New y coordinate of the top-left corner
     */
    void setPosition(double x, double y);

    /**
     * @brief Marks the brick as destroyed
     * 
     * This method sets the brick's destroyed flag to true.
     * 
     * @return std::string Status message indicating successful destruction
     */
    std::string destroy();
};

#endif  // INCLUDE_BRICK_H_