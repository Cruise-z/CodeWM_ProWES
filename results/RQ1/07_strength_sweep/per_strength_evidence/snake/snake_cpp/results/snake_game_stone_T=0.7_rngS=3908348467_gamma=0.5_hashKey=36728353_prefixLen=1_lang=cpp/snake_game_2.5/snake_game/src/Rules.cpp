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
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake object to check for collisions.
 * @param map The map object defining the game boundaries.
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check if snake head hits the map boundaries
  Position head = snake.get_head_position();
  if (head.x < 0 || head.x >= map.get_width() || 
      head.y < 0 || head.y >= map.get_height()) {
    return true;
  }
  
  // Check if snake collides with itself
  // We only need to check if the head position matches any body segment
  // (excluding the head itself, which is at index 0)
  for (size_t i = 1; i < snake.get_length(); ++i) {
    if (head.x == snake.get_head_position().x && 
        head.y == snake.get_head_position().y) {
      return true;
    }
  }
  
  return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake object to check for food consumption.
 * @param food The food object to check against.
 * @return bool True if the snake head is at the same position as the food, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  if (!food.is_active()) {
    return false;
  }
  
  Position snake_head = snake.get_head_position();
  Position food_pos = food.get_position();
  
  return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the logic for growing the snake when food is consumed
 * and generating new food after consumption.
 * 
 * @param snake The snake object to potentially grow.
 * @param food The food object to potentially consume.
 * @param map The map object to use for generating new food positions.
 * @param map_width The width of the game map.
 * @param map_height The height of the game map.
 */
void Rules::update_game_state(Snake* snake, Food* food, const Map& map, int map_width, int map_height) {
  // Check if food was consumed
  if (check_food_consumption(*snake, *food)) {
    // Grow the snake
    snake->grow();
    
    // Consume the food
    food->consume();
    
    // Generate new food
    food->generate(*snake, map_width, map_height);
  }
}