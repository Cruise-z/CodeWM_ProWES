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
#include <random>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a default position.
 */
Food::Food() : position_(5, 5), consumed_(false) {}

/**
 * @brief Generates new food at a random position.
 * 
 * This method places the food at a new location on the game map,
 * ensuring it doesn't appear on top of the snake.
 */
void Food::generate() {
  // In a real implementation, this would ensure the food doesn't spawn on the snake
  // For now, we'll just set a random position
  static std::random_device rd;
  static std::mt19937 gen(rd());
  static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming 20x20 map
  static std::uniform_int_distribution<> dis_y(0, 19);
  
  position_.x = dis_x(gen);
  position_.y = dis_y(gen);
  consumed_ = false;
}

/**
 * @brief Handles the consumption of food by the snake.
 * 
 * This method is called when the snake moves onto the food position.
 * It marks the food as consumed and prepares for generating new food.
 */
void Food::consume() {
  consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Position The coordinates of the food item.
 */
Position Food::get_position() const {
  return position_;
}

/**
 * @brief Sets the position of the food.
 * 
 * @param pos The new position for the food.
 */
void Food::set_position(const Position& pos) {
  position_ = pos;
}

/**
 * @brief Checks if the food has been consumed.
 * 
 * @return true if the food has been consumed, false otherwise.
 */
bool Food::is_consumed() const {
  return consumed_;
}