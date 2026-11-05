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

#include "Food.h"

/**
 * @brief Constructs a new Food instance.
 * 
 * @param position The initial position of the food.
 */
Food::Food(const Position& position)
    : position_(position),
      is_alive_(true) {}

/**
 * @brief Generates new food at a random position.
 * 
 * This method updates the food's position to a new random location.
 * The actual implementation of randomness is left to the caller or
 * Rules class.
 * 
 * @param new_position The new position for the food.
 */
void Food::Generate(const Position& new_position) {
  position_ = new_position;
  is_alive_ = true;
}

/**
 * @brief Consumes the food.
 * 
 * This method marks the food as consumed. Typically, after consumption,
 * a new food item should be generated.
 */
void Food::Consume() {
  is_alive_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The coordinates of the food.
 */
Food::Position Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if the food is currently active (not consumed).
 * 
 * @return bool True if the food is active, false otherwise.
 */
bool Food::IsAlive() const {
  return is_alive_;
}