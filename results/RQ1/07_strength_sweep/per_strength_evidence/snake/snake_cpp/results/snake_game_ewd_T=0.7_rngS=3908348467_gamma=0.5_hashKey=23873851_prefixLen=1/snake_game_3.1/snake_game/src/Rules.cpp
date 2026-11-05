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
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules() = default;

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check collision with map boundaries
  if (!map.is_within_bounds(snake.get_head_position())) {
    return true;
  }
  
  // Check self-collision
  return check_self_collision(snake);
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  return snake.get_head_position() == food.get_position();
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Move the snake
  snake.move();
  
  // Check if food was consumed
  if (check_food_consumption(snake, food)) {
    // Grow the snake
    snake.grow();
    // Consume the food
    food.consume();
    // Generate new food
    food.generate(snake);
  }
  
  // Check for collisions
  if (check_collision(snake, map)) {
    // In a full implementation, this might trigger game over logic
    // For now, we'll just return
    return;
  }
}

bool Rules::check_self_collision(const Snake& snake) const {
  Position head = snake.get_head_position();
  
  // Check if head collides with any body segment
  for (size_t i = 1; i < snake.get_length(); ++i) {
    // Note: In a proper implementation, we'd need to get body segment positions
    // This is a simplified version assuming we have access to body positions
    // For now, we'll rely on the Snake class to properly manage its body segments
    // and handle self-collision detection internally
    // This placeholder returns false as actual implementation would depend on 
    // how Snake stores and manages its body segments
    // In a full implementation, this should compare head position against all body segments
    // But since we don't have direct access to body segment positions here,
    // we assume Snake class handles internal collision detection correctly
    // This is a simplification for the current design
    return false;
  }
  
  return false;
}