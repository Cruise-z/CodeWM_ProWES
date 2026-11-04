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
#include <random>

/**
 * @brief Constructs a new Food object.
 * 
 * Initializes the food at a default position.
 */
Food::Food()
    : position_({0, 0}), active_(false) {}

/**
 * @brief Generates new food at a random position.
 * 
 * This method places the food at a new location, typically after
 * consumption or at game start.
 */
void Food::Generate() {
  // In a real implementation, this would use a more sophisticated
  // random number generator and ensure the position is not occupied
  // by the snake or other obstacles.
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming 20x20 map
  static std::uniform_int_distribution<> dis_y(0, 19);
  
  position_ = {dis_x(gen), dis_y(gen)};
  active_ = true;
}

/**
 * @brief Consumes the food.
 * 
 * Marks the food as consumed. Typically called when the snake
 * interacts with the food.
 */
void Food::Consume() {
  active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The coordinates of the food item.
 */
Food::Position Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if the food is currently active/visible.
 * 
 * @return bool True if the food is active, false otherwise.
 */
bool Food::IsActive() const {
  return active_;
}

/**
 * @brief Sets the current position of the food.
 * 
 * @param position The new position for the food.
 */
void Food::SetPosition(const Position& position) {
  position_ = position;
}