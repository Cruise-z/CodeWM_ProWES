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

bool Rules::checkCollision(const Snake& snake) const {
  // Get the snake's head position
  auto head_position = snake.getPosition();
  
  // Check if head collides with any body segment
  auto segments = snake.getSegments(); // This would need to be added to Snake class
  for (size_t i = 0; i < segments.size(); ++i) {
    if (head_position == segments[i]) {
      return true;
    }
  }
  
  // Check if head is outside map boundaries
  return !map_.isValidPosition(head_position);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
  return snake.getPosition() == food.getPosition();
}

void Rules::updateGameState(Snake& snake, Food& food) const {
  // Check if food is consumed
  if (checkFoodConsumption(snake, food)) {
    snake.grow();
    food.generate(map_);
  }
  
  // Check for collisions
  if (checkCollision(snake)) {
    // Handle game over logic here if needed
    // For now, we just return as the game loop will handle it
    return;
  }
  
  // Move snake
  snake.move();
}