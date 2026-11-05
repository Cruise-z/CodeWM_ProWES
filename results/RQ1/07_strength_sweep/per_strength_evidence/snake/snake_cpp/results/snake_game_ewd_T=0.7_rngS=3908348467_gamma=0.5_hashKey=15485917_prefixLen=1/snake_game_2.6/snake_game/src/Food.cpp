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
#include <algorithm>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position (invalid).
 */
Food::Food()
    : position_(Point(-1, -1)) {  // Invalid position initially
}

/**
 * @brief Generates food at a random valid position on the map.
 * 
 * This method generates a new food position that is not occupied
 * by the snake's body. It ensures that the food does not appear
 * on top of the snake.
 * 
 * @param map_width Width of the game map
 * @param map_height Height of the game map
 * @param snake Reference to the snake object to avoid generating food on snake
 */
void Food::generate(int map_width, int map_height, const Snake& snake) {
    std::random_device rd;
    std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, map_width - 1);
    std::uniform_int_distribution<> dis_y(0, map_height - 1);
    
    bool valid_position = false;
    Point new_position;
    
    // Keep generating positions until we find one that's not on the snake
    while (!valid_position) {
        new_position = Point(dis_x(gen), dis_y(gen));
        
        // Check if position is not occupied by snake
        valid_position = true;
        for (const auto& segment : snake.get_body()) {
            if (segment.x == new_position.x && segment.y == new_position.y) {
                valid_position = false;
                break;
            }
        }
    }
    
    position_ = new_position;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the current food as consumed, which typically results in
 * generating a new food item at a different location.
 */
void Food::consume() {
    // Reset position to invalid state to indicate consumption
    position_ = Point(-1, -1);
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Point representing the food position
 */
Point Food::get_position() const {
    return position_;
}