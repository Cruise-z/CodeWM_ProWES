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

Rules::Rules()
    : game_running_(true) {}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check if snake head is out of map bounds
  if (!map.is_valid_position(snake.get_position())) {
    return true;
  }
  
  // In a full implementation, we would also check for self-collision
  // For now, we assume no self-collision logic is implemented
  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  if (!food.is_available()) {
    return false;
  }
  
  return snake.get_position() == food.get_position();
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // In a more complex implementation, this could handle:
  // - Score updates
  // - Level progression
  // - Game over conditions
  // - Pause/resume logic
  
  // For now, just ensure game continues running
  game_running_ = true;
}