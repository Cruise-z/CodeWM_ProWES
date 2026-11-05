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

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::checkCollision(const Snake& snake) const {
  // Get the snake's head position
  std::vector<int> head_position = snake.getPosition();
  
  // Check if head position is outside map boundaries
  if (!map_.isValidPosition(head_position)) {
    return true;
  }
  
  // Check if snake collides with itself
  // Iterate through all body segments except the head
  for (size_t i = 1; i < snake.getLength(); ++i) {
    std::vector<int> segment = snake.getPosition();
    if (segment[0] == head_position[0] && segment[1] == head_position[1]) {
      return true;
    }
  }
  
  return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
  // Check if food is available
  if (!food.isAvailable()) {
    return false;
  }
  
  // Get snake's head position
  std::vector<int> head_position = snake.getPosition();
  
  // Get food position
  std::vector<int> food_position = food.getPosition();
  
  // Check if snake head is at the same position as food
  return (head_position[0] == food_position[0] && 
          head_position[1] == food_position[1]);
}

void Rules::updateGameState(Snake& snake, Food& food) const {
  // Check if food is consumed
  if (checkFoodConsumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Consume the food
    food.consume();
    
    // Generate new food
    food.generate(map_);
  }
}