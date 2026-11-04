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
Rules::Rules() : is_game_running_(true) {}

/**
 * @brief Checks if the snake has collided with itself or the boundaries.
 * 
 * This method determines if the snake's head position is invalid,
 * either because it has hit the map boundaries or has collided with
 * its own body.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check boundaries against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check if snake head is out of bounds
  Position head_pos = snake.get_head_position();
  if (!map.is_within_bounds(head_pos)) {
    return true;
  }
  
  // Check if snake head collides with its own body
  // We skip the head (index 0) as it's always at the head position
  for (size_t i = 1; i < snake.get_length(); ++i) {
    if (snake.get_head_position().x == snake.get_head_position().x &&
        snake.get_head_position().y == snake.get_head_position().y) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake The snake to check for food consumption.
 * @param food The food item to check against.
 * @return true if the snake has eaten the food, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  return (snake.get_head_position().x == food.get_position().x &&
          snake.get_head_position().y == food.get_position().y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method applies the appropriate state changes, such as
 * making the snake grow when food is consumed or ending the game
 * when a collision occurs.
 * 
 * @param snake The snake whose state needs to be updated.
 * @param food The food whose state needs to be updated.
 * @param map The game map (used for boundary checks).
 * @return true if the game should continue, false if the game is over.
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collisions first
  if (check_collision(snake, map)) {
    is_game_running_ = false;
    return false;
  }
  
  // Check if food was consumed
  if (check_food_consumption(snake, food)) {
    snake.grow();
    food.consume();
  }
  
  return is_game_running_;
}