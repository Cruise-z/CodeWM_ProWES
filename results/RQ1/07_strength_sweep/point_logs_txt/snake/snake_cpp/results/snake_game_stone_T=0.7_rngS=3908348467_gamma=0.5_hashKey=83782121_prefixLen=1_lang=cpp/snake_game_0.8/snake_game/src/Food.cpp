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
 * Initializes the food with a default position.
 * The food is initially marked as eaten so that it will be generated on first use.
 */
Food::Food()
    : x_position_(0),
      y_position_(0),
      is_eaten_(true) {  // Start as eaten so it gets generated on first use
}

/**
 * @brief Generates new food at a random position.
 * 
 * This method places food at a random location on the game map,
 * ensuring it doesn't overlap with the snake's current position.
 * For simplicity in this basic implementation, we just set random coordinates.
 */
void Food::Generate() {
    // Simple random generation - in a real implementation,
    // this would need to avoid snake positions
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming map width is 20
    static std::uniform_int_distribution<> dis_y(0, 19);  // Assuming map height is 20
    
    x_position_ = dis_x(gen);
    y_position_ = dis_y(gen);
    is_eaten_ = false;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the current food as eaten and prepares for generating new food.
 * This method should be called when the snake successfully eats the food.
 */
void Food::Consume() {
    is_eaten_ = true;
}