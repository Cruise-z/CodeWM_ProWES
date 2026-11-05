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
Rules::Rules() {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines whether the snake's head position is outside the map or
 * collides with any part of its own body.
 * 
 * @param snake The snake entity to check for collisions.
 * @param map The game map used for boundary checks.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check if snake head is outside the map boundaries
  auto head_pos = snake.get_head_position();
  if (!map.is_inside(head_pos)) {
    return true;
  }
  
  // Check if snake head collides with any part of its body
  auto body = snake.get_body();  // Assuming get_body() exists in Snake class
  // Skip the head (index 0) when checking for collisions with body segments
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i] == head_pos) {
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
 * @param snake The snake entity to check for food consumption.
 * @param food The food item to check against.
 * @return true if food was consumed, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  auto head_pos = snake.get_head_position();
  auto food_pos = food.get_position();
  
  return head_pos == food_pos;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as triggering snake growth
 * when food is consumed or ending the game when a collision occurs.
 * 
 * @param snake Reference to the snake whose state may change.
 * @param food Reference to the food that may be consumed.
 * @param map Reference to the game map for boundary checks.
 * @return true if the game should continue, false if the game is over.
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collisions first
  if (check_collision(snake, map)) {
    return false;  // Game over due to collision
  }
  
  // Check for food consumption
  if (check_food_consumption(snake, food)) {
    // Grow the snake when food is consumed
    snake.grow();
    
    // Consume the food
    food.consume();
  }
  
  // Game continues
  return true;
}