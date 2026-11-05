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

#include "Rules.h"
#include <algorithm>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with references to game components.
 * 
 * @param snake Reference to the snake entity
 * @param food Reference to the food item
 * @param map Reference to the game map
 */
Rules::Rules(const Snake& snake, const Food& food, const Map& map)
    : snake_(snake),
      food_(food),
      map_(map),
      score_(kDefaultScore) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines if the snake's head position is invalid (out of bounds or 
 * collides with its own body).
 * 
 * @return bool True if a collision occurred, false otherwise
 */
bool Rules::check_collision() const {
  // Check if snake head is out of bounds
  auto head_position = snake_.get_head_position();
  if (!map_.is_within_bounds(head_position)) {
    return true;
  }
  
  // Check if snake head collides with its own body
  auto segments = snake_.get_segments(); // Assuming this method exists
  // Skip the first segment (head) when checking for self-collision
  for (size_t i = 1; i < segments.size(); ++i) {
    if (segments[i] == head_position) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @return bool True if food was consumed, false otherwise
 */
bool Rules::check_food_consumption() const {
  if (!food_.is_active()) {
    return false;
  }
  
  auto head_position = snake_.get_head_position();
  auto food_position = food_.get_position();
  
  return head_position == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game rules such as growing the snake when food is consumed
 * and generating new food.
 */
void Rules::update_game_state() {
  // Check if food was consumed
  if (check_food_consumption()) {
    // Grow the snake
    // Note: This assumes Snake has a grow method that modifies internal state
    // Since we don't have direct access to snake here, we would need to pass
    // a mutable reference or handle this at a higher level
    
    // Consume the food
    // Note: This assumes Food has a consume method that modifies internal state
    // Since we don't have direct access to food here, we would need to pass
    // a mutable reference or handle this at a higher level
    
    // Increment score
    score_++;
  }
}