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
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {}

/**
 * @brief Checks if the snake has collided with itself or the map boundary.
 * 
 * Determines if the snake's head position is invalid due to self-collision
 * or boundary collision.
 * 
 * @param snake The snake entity to check
 * @param map The game map to check against
 * @return bool True if a collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head_pos = snake.get_head_position();
  
  // Check if head position is outside map boundaries
  if (!map.is_within_boundaries(head_pos)) {
    return true;
  }
  
  // Check if snake collides with itself
  auto body = snake.get_body();
  // Skip the head when checking for self-collision
  auto body_without_head = std::vector<Snake::Position>(body.begin() + 1, body.end());
  
  // Check if head position matches any body segment
  return std::find(body_without_head.begin(), body_without_head.end(), head_pos) 
         != body_without_head.end();
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake The snake entity to check
 * @param food The food item to check against
 * @return bool True if food was consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  // If food is already consumed, no need to check
  if (food.is_consumed()) {
    return false;
  }
  
  // Compare snake head position with food position
  return snake.get_head_position() == food.get_position();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game rules to update the state, such as growing the snake when
 * food is consumed.
 * 
 * @param snake The snake entity to update
 * @param food The food item to potentially consume
 * @param map The game map (used for boundary checks)
 * @return bool True if the game state was updated successfully, false if game over
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // First, check for collisions which end the game
  if (check_collision(snake, map)) {
    return false;
  }
  
  // Then check for food consumption
  if (check_food_consumption(snake, food)) {
    // Grow the snake when food is eaten
    snake.grow();
    
    // Mark current food as consumed
    food.consume();
    
    // Generate new food at a different location
    food.generate();
  }
  
  // If we reach here, game continues
  return true;
}