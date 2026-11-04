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
#include "Snake.h"
#include <algorithm>
#include <stdexcept>

/**
 * @brief Constructs a new Food instance.
 * 
 * @param map The game map where food will be generated.
 */
Food::Food(const Map& map)
    : map_(map),
      position_({0, 0}),
      is_eaten_(true),  // Initially no food
      rng_(std::random_device{}()) {
}

/**
 * @brief Generates new food at a random position on the map.
 * 
 * This method places food at a location that does not collide with
 * the snake's current position or other obstacles.
 * 
 * @param snake The snake whose position should be avoided when generating food.
 */
void Food::Generate(const Snake& snake) {
  // If there's already food, consume it first
  if (!is_eaten_) {
    Consume();
  }

  // Get all snake segments for collision checking
  auto snake_segments = snake.GetSegments();
  
  // Create a set of occupied positions for quick lookup
  std::set<Point> occupied_positions(snake_segments.begin(), snake_segments.end());
  
  // Try to find a valid position for food
  int max_attempts = 100;  // Prevent infinite loops
  int attempts = 0;
  
  std::uniform_int_distribution<int> x_dist(0, map_.GetWidth() - 1);
  std::uniform_int_distribution<int> y_dist(0, map_.GetHeight() - 1);
  
  Point new_position;
  bool valid_position = false;
  
  while (!valid_position && attempts < max_attempts) {
    new_position = {x_dist(rng_), y_dist(rng_)};
    
    // Check if position is within bounds
    if (map_.IsWithinBounds(new_position)) {
      // Check if position is not occupied by snake
      if (occupied_positions.find(new_position) == occupied_positions.end()) {
        valid_position = true;
      }
    }
    
    attempts++;
  }
  
  if (!valid_position) {
    throw std::runtime_error("Could not generate valid food position after maximum attempts");
  }
  
  position_ = new_position;
  is_eaten_ = false;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the current food as eaten and prepares for generating new food.
 */
void Food::Consume() {
  is_eaten_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The position of the food as a Point.
 */
Point Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if there is currently food on the map.
 * 
 * @return true if food exists, false otherwise.
 */
bool Food::IsEaten() const {
  return is_eaten_;
}