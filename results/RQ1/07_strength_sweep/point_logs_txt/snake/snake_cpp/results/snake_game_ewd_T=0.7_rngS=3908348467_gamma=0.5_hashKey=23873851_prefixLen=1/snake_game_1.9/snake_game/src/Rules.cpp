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

Rules::Rules()
    : game_running_(true) {}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head = snake.get_head();
  
  // Check if head is outside map boundaries
  if (!map.is_valid_position(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  auto positions = snake.get_positions();
  // Remove head from positions since we're checking if head collides with body
  positions.erase(positions.begin());
  
  // Check if head position matches any body segment
  return std::find(positions.begin(), positions.end(), head) != positions.end();
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  // Check if food is active and snake head is at food position
  if (!food.is_active()) {
    return false;
  }
  
  return snake.get_head() == food.get_position();
}

bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (check_collision(snake, map)) {
    game_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (check_food_consumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Consume the food
    food.consume();
    
    // Generate new food at a random position
    food.generate(map.get_width() - 1, map.get_height() - 1);
  }
  
  return game_running_;
}