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
    : is_running_(true) {
}

/**
 * @brief Checks for collisions between snake and game boundaries or itself.
 * 
 * Determines if the snake has collided with the map boundaries or with
 * its own body segments.
 * 
 * @param snake The snake entity to check for collisions.
 * @param map The game map boundaries.
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Get snake head position
  Position head = snake.get_head_position();
  
  // Check boundary collision
  if (head.x < 0 || head.x >= map.get_width() || 
      head.y < 0 || head.y >= map.get_height()) {
    return true;
  }
  
  // Check self collision (skip the head)
  auto body = snake.get_body();
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i].x == head.x && body[i].y == head.y) {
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
 * @param snake The snake entity to check.
 * @param food The food item to check against.
 * @return bool True if food was consumed, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  if (!food.is_active()) {
    return false;
  }
  
  Position head = snake.get_head_position();
  Position food_pos = food.get_position();
  
  return (head.x == food_pos.x && head.y == food_pos.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game rules to transition from the current state to the next
 * state, including handling food consumption and snake growth.
 * 
 * @param snake The snake entity to update.
 * @param food The food item to update.
 * @param map The game map for boundary checks.
 */
void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check if food was consumed
  if (check_food_consumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Consume the food
    food.consume();
  }
}