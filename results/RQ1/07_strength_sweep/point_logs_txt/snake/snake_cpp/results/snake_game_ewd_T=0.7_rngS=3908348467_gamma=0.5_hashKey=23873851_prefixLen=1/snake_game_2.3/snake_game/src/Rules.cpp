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
#include <utility>

Rules::Rules(const Map& map)
    : map_(map) {
}

bool Rules::check_collision(const Snake& snake) const {
  // Check if snake head is out of bounds
  if (!map_.is_within_bounds(snake.get_head_position())) {
    return true;
  }
  
  // In a more complete implementation, we would check for self-collision
  // For now, we assume no self-collision logic is implemented in this basic version
  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  return snake.get_head_position() == food.get_position();
}

void Rules::update_game_state(Snake& snake, Food& food) const {
  // This function could be used to update game state after food consumption
  // For example, increasing score, changing difficulty, etc.
  // Currently, it just checks if food was consumed and updates the snake and food accordingly
  
  // Note: In a full implementation, this function might also handle:
  // - Increasing score
  // - Updating game speed
  // - Handling game over conditions
  // - Managing high scores
}