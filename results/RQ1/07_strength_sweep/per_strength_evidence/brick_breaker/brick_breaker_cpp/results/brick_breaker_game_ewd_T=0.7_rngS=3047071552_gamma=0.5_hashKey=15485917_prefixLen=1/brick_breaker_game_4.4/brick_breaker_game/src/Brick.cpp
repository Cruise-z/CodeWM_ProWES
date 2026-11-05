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

#include "Brick.h"
#include <string>

/**
 * @brief Constructs a new Brick object with default properties
 * 
 * Initializes the brick with default position (0, 0), size (50, 20), and not destroyed
 */
Brick::Brick() 
    : x_(0.0), y_(0.0), width_(50.0), height_(20.0), destroyed_(false) {}

/**
 * @brief Constructs a new Brick object with specified properties
 * 
 * @param x Initial x position
 * @param y Initial y position
 * @param width Brick width
 * @param height Brick height
 */
Brick::Brick(double x, double y, double width, double height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

/**
 * @brief Gets the current x position of the brick
 * 
 * @return double The x coordinate
 */
double Brick::getX() const {
    return x_;
}

/**
 * @brief Gets the current y position of the brick
 * 
 * @return double The y coordinate
 */
double Brick::getY() const {
    return y_;
}

/**
 * @brief Gets the width of the brick
 * 
 * @return double The brick width
 */
double Brick::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the brick
 * 
 * @return double The brick height
 */
double Brick::getHeight() const {
    return height_;
}

/**
 * @brief Checks if the brick has been destroyed
 * 
 * @return bool True if the brick is destroyed, false otherwise
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Sets the position of the brick
 * 
 * @param x New x position
 * @param y New y position
 */
void Brick::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Marks the brick as destroyed
 * 
 * @return std::string Status message indicating successful destruction
 */
std::string Brick::destroy() {
    destroyed_ = true;
    return "Brick destroyed successfully";
}