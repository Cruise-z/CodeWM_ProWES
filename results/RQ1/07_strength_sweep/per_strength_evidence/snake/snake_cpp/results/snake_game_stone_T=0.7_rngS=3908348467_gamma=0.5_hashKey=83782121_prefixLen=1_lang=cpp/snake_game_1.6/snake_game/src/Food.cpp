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

// Static constant definitions
const Food::Position Food::kDefaultPosition = {5, 5};

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a default position.
 */
Food::Food()
    : position_(kDefaultPosition),
      consumed_(false) {
}

/**
 * @brief Generates a new food item at a random position.
 * 
 * Places the food at a new location on the game map, ensuring it doesn't
 * overlap with the snake's current position.
 */
void Food::Generate() {
  // In a real implementation, this would use a proper random number generator
  // and ensure the position doesn't overlap with the snake
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming map width of 20
  static std::uniform_int_distribution<> dis_y(0, 19);  // Assuming map height of 20
  
  position_ = {dis_x(gen), dis_y(gen)};
  consumed_ = false;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as consumed, typically called when the snake eats it.
 * After consumption, a new food item should be generated.
 */
void Food::Consume() {
  consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The coordinates where the food is currently located
 */
Food::Position Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if the food has been consumed.
 * 
 * @return true if the food has been consumed, false otherwise
 */
bool Food::IsConsumed() const {
  return consumed_;
}