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
#include <algorithm>

Rules::Rules() : is_running_(true) {
  // Constructor initializes the rules engine
}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head_position = snake.get_head_position();
  
  // Check if head is outside map boundaries
  if (!map.is_within_boundaries(head_position)) {
    return true;
  }
  
  // Check if head collides with any body segment
  auto body_positions = snake.get_body_positions();
  // Skip the head (index 0) when checking for collision with body
  for (size_t i = 1; i < body_positions.size(); ++i) {
    if (body_positions[i] == head_position) {
      return true;
    }
  }
  
  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  // Get the snake's head position
  auto head_position = snake.get_head_position();
  
  // Get the food's position
  auto food_position = food.get_position();
  
  // Check if snake head is at the same position as food
  return (head_position == food_position);
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check if food was consumed
  if (food.is_consumed()) {
    // Food has already been consumed, nothing to do here
    return;
  }
  
  // Check if snake has consumed the food
  if (check_food_consumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Consume the food
    food.consume();
    
    // Generate new food at a different location
    food.generate(snake.get_head_position(), snake.get_body_positions());
  }
}