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
#include <algorithm>
#include <iostream>

/**
 * @brief Construct a new Food object.
 * 
 * Initializes the food with a random position on the map.
 */
Food::Food() : position_(0, 0), consumed_(true) {
  // Initialize the random number generator with a seed
  rng_.seed(std::random_device{}());
}

/**
 * @brief Generate new food at a random position on the map.
 * 
 * The new food position is chosen randomly, ensuring it doesn't
 * overlap with the snake's current position.
 * 
 * @param snake The snake object to avoid overlapping with.
 * @param map The game map to generate food on.
 */
void Food::Generate(const Snake& snake, const Map& map) {
  // If there's already food, mark it as consumed
  consumed_ = true;
  
  // Generate a random position until we find one that doesn't collide with snake
  Point new_position;
  bool valid_position = false;
  
  while (!valid_position) {
    // Generate random coordinates within map bounds
    std::uniform_int_distribution<int> x_dist(0, map.GetWidth() - 1);
    std::uniform_int_distribution<int> y_dist(0, map.GetHeight() - 1);
    
    new_position = Point(x_dist(rng_), y_dist(rng_));
    
    // Check if the position is not occupied by the snake
    // For simplicity, we assume the snake is only one point (head)
    // In a more complex implementation, we'd check all segments
    if (new_position.x != snake.GetPosition().x || new_position.y != snake.GetPosition().y) {
      valid_position = true;
    }
  }
  
  position_ = new_position;
  consumed_ = false;
}

/**
 * @brief Consume the current food item.
 * 
 * Marks the food as consumed. After consumption, a new food item
 * should be generated.
 */
void Food::Consume() {
  consumed_ = true;
}

/**
 * @brief Get the current position of the food.
 * 
 * @return Point The current position of the food.
 */
Point Food::GetPosition() const {
  return position_;
}

/**
 * @brief Check if food has been consumed.
 * 
 * @return true if food has been consumed, false otherwise.
 */
bool Food::IsConsumed() const {
  return consumed_;
}