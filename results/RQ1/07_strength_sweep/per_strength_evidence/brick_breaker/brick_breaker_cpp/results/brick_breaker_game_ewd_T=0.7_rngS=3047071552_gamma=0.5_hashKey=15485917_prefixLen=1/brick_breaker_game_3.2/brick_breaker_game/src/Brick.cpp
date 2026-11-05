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

/**
 * @brief Construct a new Brick object with default parameters
 * 
 * Creates a brick with default position (0, 0), width 50.0, height 20.0,
 * and not destroyed.
 */
Brick::Brick() 
    : x_(0.0), 
      y_(0.0), 
      width_(50.0), 
      height_(20.0), 
      destroyed_(false) {}

/**
 * @brief Construct a new Brick object with custom parameters
 * 
 * @param x Initial x coordinate of the top-left corner
 * @param y Initial y coordinate of the top-left corner
 * @param width Width of the brick
 * @param height Height of the brick
 */
Brick::Brick(double x, double y, double width, double height)
    : x_(x), 
      y_(y), 
      width_(width), 
      height_(height), 
      destroyed_(false) {}

/**
 * @brief Get the current x coordinate of the brick's top-left corner
 * 
 * @return double The x coordinate
 */
double Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the brick's top-left corner
 * 
 * @return double The y coordinate
 */
double Brick::getY() const {
    return y_;
}

/**
 * @brief Get the width of the brick
 * 
 * @return double The width
 */
double Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the brick
 * 
 * @return double The height
 */
double Brick::getHeight() const {
    return height_;
}

/**
 * @brief Check if the brick has been destroyed
 * 
 * @return bool True if the brick is destroyed, false otherwise
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Mark the brick as destroyed
 * 
 * This method sets the destroyed flag to true, indicating that the brick
 * should no longer be rendered or considered in collision detection.
 */
void Brick::destroy() {
    destroyed_ = true;
}