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

Rules::Rules() = default;

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check boundary collision
  auto head_pos = snake.get_head_position();
  if (!map.is_valid_position(head_pos)) {
    return true;
  }
  
  // Check self collision
  return check_self_collision(snake);
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  if (!food.is_available()) {
    return false;
  }
  
  auto snake_head = snake.get_head_position();
  auto food_pos = food.get_position();
  
  return (snake_head.first == food_pos.first && 
          snake_head.second == food_pos.second);
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (check_collision(snake, map)) {
    // Game over logic would go here
    return;
  }
  
  // Check for food consumption
  if (check_food_consumption(snake, food)) {
    // Grow snake
    snake.grow();
    
    // Consume food
    food.consume();
    
    // Generate new food
    food.generate(map.get_width(), map.get_height());
  }
}

bool Rules::check_self_collision(const Snake& snake) const {
  auto head_pos = snake.get_head_position();
  auto body_segments = snake.get_length();
  
  // Start from index 1 to skip the head
  for (size_t i = 1; i < body_segments; ++i) {
    // In a more complete implementation, we'd access the body segments
    // For now, we'll assume collision detection happens at the move level
    // This is a simplified version
    return false;
  }
  
  return false;
}

}  // namespace snake_game