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

Rules::Rules() : game_over_(false) {}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check if snake head is out of bounds
  if (!map.IsWithinBounds(snake.GetPosition())) {
    return true;
  }
  
  // Check if snake head collides with its own body
  const auto& body = snake.GetBody();
  if (body.size() < 2) {
    return false;
  }
  
  // Start from index 1 to skip the head
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[0] == body[i]) {
      return true;
    }
  }
  
  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  // Check if food is active and snake head is at the same position as food
  if (!food.IsActive()) {
    return false;
  }
  
  return snake.GetPosition() == food.GetPosition();
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collision and set game over flag if needed
  if (check_collision(snake, map)) {
    game_over_ = true;
    return;
  }
  
  // Check for food consumption
  if (check_food_consumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Consume the food
    food.consume();
    
    // Generate new food at a different position
    food.generate();
  }
}