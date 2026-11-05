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
 * Initializes the rules engine with default settings.
 */
Rules::Rules()
    : score_(0) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines whether the snake's head position is invalid due to collision
 * with its own body or the game map boundaries.
 * 
 * @param snake The snake entity to check
 * @param map The game map to check against
 * @return bool True if a collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head_pos = snake.get_head_position();
  
  // Check if head is outside map boundaries
  if (!map.is_within_boundaries(head_pos)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  auto body_positions = snake.get_body_positions();
  // Remove the head position from body positions for comparison
  if (body_positions.empty()) {
    return false;
  }
  body_positions.erase(body_positions.begin()); // Remove head position
  
  // Check if head position matches any body segment
  return std::find(body_positions.begin(), body_positions.end(), head_pos) != body_positions.end();
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines whether the snake's head position matches the food position.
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
  
  // Get positions
  auto snake_head = snake.get_head_position();
  auto food_pos = food.get_position();
  
  // Check if they match
  return snake_head == food_pos;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies the rules to update the game state, such as growing the snake
 * when food is consumed or ending the game when a collision occurs.
 * 
 * @param snake The snake entity to update
 * @param food The food item to update
 * @param map The game map to check against
 * @return bool True if the game should continue, false if game over
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collision first
  if (check_collision(snake, map)) {
    return false; // Game over
  }
  
  // Check if food was consumed
  if (check_food_consumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Mark food as consumed
    food.consume();
    
    // Increment score
    score_ += kDefaultScoreIncrement;
  }
  
  // Generate new food if previous was consumed
  if (food.is_consumed()) {
    food.generate();
  }
  
  // Game continues
  return true;
}