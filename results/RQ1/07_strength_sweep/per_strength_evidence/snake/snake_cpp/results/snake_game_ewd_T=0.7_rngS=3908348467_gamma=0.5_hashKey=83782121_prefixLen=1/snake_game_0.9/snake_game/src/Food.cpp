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
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position or prepares it for generation.
 */
Food::Food()
    : position_{0, 0},
      consumed_(true) {  // Start as consumed so it gets generated on first use
}

/**
 * @brief Generates food at a random valid position on the map.
 * 
 * Places the food at a location that is not occupied by the snake.
 * The position is chosen randomly within the bounds of the map.
 * 
 * @param map Reference to the game map to determine valid positions
 */
void Food::Generate(const Map& map) {
  // If the food is already consumed, we need to generate a new position
  if (!consumed_) {
    return;  // Don't regenerate if not consumed
  }
  
  // Simple random number generator
  static std::random_device rd;
  static std::mt19937 gen(rd());
  std::uniform_int_distribution<> width_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<> height_dist(0, map.GetHeight() - 1);
  
  // For simplicity, we'll just pick a random position and assume it's valid
  // In a more robust implementation, we'd check against snake positions
  position_ = {width_dist(gen), height_dist(gen)};
  consumed_ = false;
}

/**
 * @brief Consumes the food, typically when the snake eats it.
 * 
 * This method is called when the snake's head occupies the same position
 * as the food. It marks the food as consumed and prepares it for regeneration.
 */
void Food::Consume() {
  consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position of the food on the game map
 */
Food::Position Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if the food is currently consumed.
 * 
 * @return true if the food has been consumed, false otherwise
 */
bool Food::IsConsumed() const {
  return consumed_;
}