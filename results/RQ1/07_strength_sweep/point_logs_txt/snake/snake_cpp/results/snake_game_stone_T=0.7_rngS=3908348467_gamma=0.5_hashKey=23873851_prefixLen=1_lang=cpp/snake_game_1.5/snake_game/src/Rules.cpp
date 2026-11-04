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
 * @brief Constructs a new Rules object.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() : score_(0) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Evaluates whether the snake's current head position violates any game
 * boundary conditions or causes a self-collision.
 * 
 * @param snake The snake to check for collisions
 * @param map The game map to check against
 * @return bool True if a collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check if snake head is within map boundaries
  if (!map.is_within_bounds(snake.get_head_x(), snake.get_head_y())) {
    return true;
  }
  
  // In a more complete implementation, this would check for self-collision
  // For now, we assume no self-collision in this simplified version
  return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines whether the snake's head position matches the food position.
 * 
 * @param snake The snake to check for food consumption
 * @param food The food to check against
 * @return bool True if food was consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  // Check if snake head is at the same position as food
  return (snake.get_head_x() == food.get_x() && 
          snake.get_head_y() == food.get_y() &&
          food.is_available());
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game rules to update the state of the snake and food after each
 * game tick. This includes growing the snake when food is consumed and
 * generating new food.
 * 
 * @param snake The snake whose state needs updating
 * @param food The food whose state needs updating
 * @param map The game map (used for boundary checking)
 * @return bool True if the game should continue, false if game over
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (check_collision(snake, map)) {
    return false;  // Game over
  }
  
  // Check for food consumption
  if (check_food_consumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Consume the food
    food.consume();
    
    // Increment score
    score_ += kDefaultScoreIncrement;
    
    // Generate new food
    food.generate();
  }
  
  // Game continues
  return true;
}