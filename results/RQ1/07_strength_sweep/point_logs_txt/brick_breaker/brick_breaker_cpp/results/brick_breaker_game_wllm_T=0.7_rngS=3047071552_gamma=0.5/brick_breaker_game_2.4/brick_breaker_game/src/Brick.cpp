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
 * @brief Constructs a new Brick object with default position and alive state.
 */
Brick::Brick()
    : x_(0),
      y_(0),
      alive_(true) {}

/**
 * @brief Destroys the brick.
 * 
 * Sets the brick's state to dead.
 */
void Brick::destroy() {
  alive_ = false;
}

/**
 * @brief Sets the brick's position.
 * 
 * @param x The new x coordinate
 * @param y The new y coordinate
 */
void Brick::setPosition(int x, int y) {
  x_ = x;
  y_ = y;
}

/**
 * @brief Gets the brick's current x position.
 * 
 * @return The x coordinate of the brick
 */
int Brick::getPositionX() const {
  return x_;
}

/**
 * @brief Gets the brick's current y position.
 * 
 * @return The y coordinate of the brick
 */
int Brick::getPositionY() const {
  return y_;
}

/**
 * @brief Checks if the brick is alive.
 * 
 * @return true if the brick is alive, false otherwise
 */
bool Brick::isAlive() const {
  return alive_;
}