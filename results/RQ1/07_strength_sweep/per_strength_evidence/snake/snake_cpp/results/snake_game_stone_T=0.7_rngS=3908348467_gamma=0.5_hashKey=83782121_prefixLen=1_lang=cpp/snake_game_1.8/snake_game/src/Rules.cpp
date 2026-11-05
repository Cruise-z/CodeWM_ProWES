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

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines whether the snake's head position is invalid due to collision
 * with its own body or the game map boundaries.
 * 
 * @param snake The snake entity to check for collisions.
 * @param map The game map to check against boundaries.
 * @return bool True if a collision occurred, false otherwise.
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
  for (size_t i = 1; i < body_positions.size(); ++i) {  // Start from index 1 to skip head
    if (body_positions[i] == head_pos) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines whether the snake's head position matches the food position.
 * 
 * @param snake The snake entity to check.
 * @param food The food item to check against.
 * @return bool True if food was consumed, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  // Only check if food is not already consumed
  if (food.is_consumed()) {
    return false;
  }
  
  // Get positions
  auto snake_head = snake.get_head_position();
  auto food_pos = food.get_position();
  
  // Check if snake head is at the same position as food
  return snake_head == food_pos;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies the rules to update the game state, such as making the snake grow
 * when food is consumed.
 * 
 * @param snake The snake entity to potentially grow.
 * @param food The food item to potentially consume.
 */
void Rules::update_game_state(Snake& snake, Food& food) const {
  // Check if food was consumed
  if (check_food_consumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Consume the food
    food.consume();
  }
}