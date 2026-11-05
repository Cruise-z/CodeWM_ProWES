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
#include <stdexcept>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with references to the game components
 * that it will operate on.
 * 
 * @param snake Reference to the snake object.
 * @param food Reference to the food object.
 * @param map Reference to the map object.
 */
Rules::Rules(Snake& snake, Food& food, Map& map)
    : snake_(snake),
      food_(food),
      map_(map) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * This method determines if the snake's head position is invalid due to
 * collision with its own body or the map edges.
 * 
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::check_collision() const {
  // Get snake head position
  const auto& head_position = snake_.get_position();
  
  // Check if head is outside map boundaries
  if (!map_.is_within_bounds(head_position)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding head itself)
  const auto& body = snake_.get_body();  // This method needs to be added to Snake class
  for (size_t i = 1; i < body.size(); ++i) {  // Start from index 1 to skip head
    if (body[i][0] == head_position[0] && body[i][1] == head_position[1]) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * This method compares the snake's head position with the food position
 * to determine if the snake has eaten the food.
 * 
 * @return bool True if food was consumed, false otherwise.
 */
bool Rules::check_food_consumption() const {
  // Only check if food hasn't been consumed yet
  if (food_.is_consumed()) {
    return false;
  }
  
  // Get snake head position
  const auto& head_position = snake_.get_position();
  
  // Get food position
  const auto& food_position = food_.get_position();
  
  // Check if positions match
  return (head_position[0] == food_position[0] && 
          head_position[1] == food_position[1]);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method applies the appropriate rule actions based on whether
 * the snake has collided or consumed food. It may cause the snake to grow
 * or end the game.
 * 
 * @param snake_positions Vector of current snake positions to avoid during food generation.
 * @param map_width Width of the game map.
 * @param map_height Height of the game map.
 * @return bool True if the game should continue, false if it's over.
 */
bool Rules::update_game_state(
    const std::vector<std::vector<std::int32_t>>& snake_positions,
    std::int32_t map_width,
    std::int32_t map_height) {
  // Check for collision first
  if (check_collision()) {
    return false;  // Game over due to collision
  }
  
  // Check for food consumption
  if (check_food_consumption()) {
    // Consume the food
    food_.consume();
    
    // Grow the snake
    snake_.grow();
    
    // Generate new food at a valid position
    food_.generate(snake_positions, map_width, map_height);
  }
  
  // If no collision and no game over condition, continue
  return true;
}