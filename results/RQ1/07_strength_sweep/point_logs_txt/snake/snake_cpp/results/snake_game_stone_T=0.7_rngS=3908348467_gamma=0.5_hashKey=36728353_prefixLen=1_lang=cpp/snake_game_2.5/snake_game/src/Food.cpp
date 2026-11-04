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

#include "Food.h"
#include <algorithm>
#include <set>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position and state.
 */
Food::Food()
    : position_(0, 0),
      active_(false),
      rng_(std::random_device{}()) {
}

/**
 * @brief Generates new food at a random position on the map.
 * 
 * The new food position is chosen randomly, ensuring it does not
 * overlap with the snake's current body positions.
 * 
 * @param snake The snake object to avoid placing food on top of.
 * @param map_width The width of the game map.
 * @param map_height The height of the game map.
 */
void Food::generate(const Snake& snake, int map_width, int map_height) {
  // Create a set of all snake positions for quick lookup
  std::set<Position> snake_positions;
  for (size_t i = 0; i < snake.get_length(); ++i) {
    snake_positions.insert(snake.get_head_position());
  }
  
  // Generate a random position that doesn't overlap with snake
  std::uniform_int_distribution<int> x_dist(0, map_width - 1);
  std::uniform_int_distribution<int> y_dist(0, map_height - 1);
  
  Position new_position;
  bool valid_position = false;
  
  while (!valid_position) {
    new_position = Position(x_dist(rng_), y_dist(rng_));
    
    // Check if the position is not occupied by the snake
    if (snake_positions.find(new_position) == snake_positions.end()) {
      valid_position = true;
    }
  }
  
  position_ = new_position;
  active_ = true;
}

/**
 * @brief Consumes the food, making it disappear.
 * 
 * This method is called when the snake eats the food.
 */
void Food::consume() {
  active_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The coordinates of the food.
 */
Position Food::get_position() const {
  return position_;
}

/**
 * @brief Checks if the food is currently active (visible and consumable).
 * 
 * @return bool True if the food is active, false otherwise.
 */
bool Food::is_active() const {
  return active_;
}

/**
 * @brief Sets the position of the food.
 * 
 * @param pos The new position for the food.
 */
void Food::set_position(const Position& pos) {
  position_ = pos;
}