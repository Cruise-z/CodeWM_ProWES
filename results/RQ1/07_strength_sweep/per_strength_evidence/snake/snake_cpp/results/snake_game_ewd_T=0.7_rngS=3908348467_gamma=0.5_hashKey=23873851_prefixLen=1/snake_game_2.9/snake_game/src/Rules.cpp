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

Rules::Rules(const Snake& snake, const Food& food, const Map& map)
    : snake_(snake),
      food_(food),
      map_(map) {
}

bool Rules::check_collision() const {
  // Check collision with boundaries
  auto snake_head = snake_.get_position();
  if (map_.check_boundary_collision(snake_head)) {
    return true;
  }

  // Check collision with self (snake body segments)
  auto body = snake_.get_body();  // Assuming Snake has get_body() method
  // Skip the head (first element) as it's the same as snake_head
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i] == snake_head) {
      return true;
    }
  }

  return false;
}

bool Rules::check_food_consumption() const {
  // Check if snake head position matches food position
  return (snake_.get_position() == food_.get_position() && food_.is_active());
}

void Rules::update_game_state() {
  // In a more complex game, this could update scores, levels, etc.
  // For now, it's a placeholder for potential future enhancements
}