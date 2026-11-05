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

namespace snake_game {

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check if snake head is out of bounds
  auto head_position = snake.get_head_position();
  if (!map.is_within_bounds(head_position)) {
    return true;
  }

  // Check if snake head collides with any body segment
  auto snake_positions = snake.get_positions();
  // Skip the head (first element) since we're checking for collision with body
  for (size_t i = 1; i < snake_positions.size(); ++i) {
    if (positions_equal(head_position, snake_positions[i])) {
      return true;
    }
  }

  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  if (food.is_consumed()) {
    return false;
  }
  
  auto snake_head = snake.get_head_position();
  auto food_position = food.get_position();
  
  return positions_equal(snake_head, food_position);
}

bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collision
  if (check_collision(snake, map)) {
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
  
  return true;
}

bool Rules::positions_equal(std::pair<int, int> pos1, std::pair<int, int> pos2) const {
  return (pos1.first == pos2.first && pos1.second == pos2.second);
}

}  // namespace snake_game