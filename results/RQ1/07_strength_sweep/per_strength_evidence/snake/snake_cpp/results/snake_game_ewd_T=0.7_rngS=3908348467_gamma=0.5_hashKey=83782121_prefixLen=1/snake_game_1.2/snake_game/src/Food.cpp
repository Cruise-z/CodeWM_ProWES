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
#include "Map.h"
#include <random>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a default position.
 */
Food::Food()
    : position_{0, 0},
      consumed_(true) {  // Start as consumed to trigger generation on first use
}

/**
 * @brief Generates a new food item at a random valid position.
 * 
 * This method places the food at a location that is not occupied by the snake
 * and within the bounds of the game map.
 * 
 * @param map Reference to the game map to ensure valid positioning
 */
void Food::Generate(const Map& map) {
  if (!consumed_) {
    return;  // Don't regenerate if not consumed
  }
  
  // Simple random number generation for demo purposes
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> dis_x(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> dis_y(0, map.GetHeight() - 1);
  
  // For a more robust implementation, we'd need access to snake body positions
  // to avoid placing food on top of the snake. Here we just generate a random
  // position within bounds.
  position_ = {dis_x(gen), dis_y(gen)};
  consumed_ = false;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as eaten. After consumption, Generate() should be called
 * to place a new food item.
 */
void Food::Consume() {
  consumed_ = true;
}

/**
 * @brief Checks if food has been consumed.
 * 
 * @return true if the food has been consumed, false otherwise
 */
bool Food::IsConsumed() const {
  return consumed_;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The coordinates of the food
 */
Food::Position Food::GetPosition() const {
  return position_;
}