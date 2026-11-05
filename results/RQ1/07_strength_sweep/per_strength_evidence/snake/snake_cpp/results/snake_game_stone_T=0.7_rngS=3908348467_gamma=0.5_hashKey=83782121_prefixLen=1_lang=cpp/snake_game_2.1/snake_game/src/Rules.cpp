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
Rules::Rules() : score_(0) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Evaluates the current snake position against game boundaries and its own body
 * to determine if a collision has occurred.
 * 
 * @param snake The snake entity to check for collisions
 * @param map The game map to check boundaries against
 * @return bool True if a collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head_position = snake.get_head_position();
  
  // Check if head is outside map boundaries
  if (!map.is_within_boundaries(head_position)) {
    return true;
  }
  
  // Check if head collides with any body segment
  auto body_positions = snake.get_body_positions();
  // Skip the head (index 0) when checking for self-collision
  for (size_t i = 1; i < body_positions.size(); ++i) {
    if (body_positions[i] == head_position) {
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
 * @param snake The snake entity to check
 * @param food The food item to check against
 * @return bool True if food was consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  if (food.is_consumed()) {
    return false;
  }
  
  auto snake_head = snake.get_head_position();
  auto food_position = food.get_position();
  
  return snake_head == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies the appropriate game state changes such as growing the snake
 * when food is consumed or ending the game when a collision occurs.
 * 
 * @param snake The snake entity to potentially grow
 * @param food The food item to potentially consume
 * @param map The game map for boundary checking
 * @return bool True if the game should continue, false if game over
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collisions first
  if (check_collision(snake, map)) {
    return false; // Game over
  }
  
  // Check for food consumption
  if (check_food_consumption(snake, food)) {
    snake.grow();
    food.consume();
    score_ += kDefaultScoreIncrement;
    
    // Generate new food after consumption
    food.generate();
  }
  
  return true; // Game continues
}