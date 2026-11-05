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
#include <vector>

Rules::Rules(const Map& map)
    : map_(map) {}

bool Rules::checkCollision(const Snake& snake) const {
  // Get the snake's head position
  std::vector<int> head_position = snake.getPosition();
  int head_x = head_position[0];
  int head_y = head_position[1];
  
  // Check if the snake's head is out of bounds
  if (!map_.isWithinBounds(head_x, head_y)) {
    return true;
  }
  
  // Check if the snake collides with itself
  // In a simplified implementation, we assume no self-collision detection
  // In a real implementation, this would check if the head position matches
  // any of the body segments
  return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
  // Get positions of snake head and food
  std::vector<int> snake_head = snake.getPosition();
  std::vector<int> food_position = food.getPosition();
  
  // Check if snake head position matches food position
  return (snake_head[0] == food_position[0] && snake_head[1] == food_position[1]);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
  // In this simple implementation, we don't need to do anything here
  // The game state is updated through other mechanisms:
  // - Movement happens in Snake::move()
  // - Growth happens in Snake::grow()
  // - Food generation happens in Game::run()
  // - Collision checking happens in Rules::checkCollision()
  // - Food consumption checking happens in Rules::checkFoodConsumption()
}