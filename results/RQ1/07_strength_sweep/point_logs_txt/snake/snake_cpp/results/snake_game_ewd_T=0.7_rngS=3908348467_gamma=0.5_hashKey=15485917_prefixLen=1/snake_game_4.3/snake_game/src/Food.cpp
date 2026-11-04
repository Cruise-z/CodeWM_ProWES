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
#include "Map.h"
#include <random>

/**
 * @brief Constructs a new Food instance.
 * 
 * @param position The initial position of the food (x, y)
 */
Food::Food(std::pair<int, int> position) 
    : position_(position), 
      active_(true) {
}

/**
 * @brief Generates new food at a random valid position on the map.
 * 
 * @param map The game map used to determine valid positions
 */
void Food::generate(const Map& map) {
    if (!active_) {
        // If food is not active, we need to place it at a random valid position
        static std::random_device rd;
        static std::mt19937 gen(rd());
        static std::uniform_int_distribution<> width_dist(0, map.get_width() - 1);
        static std::uniform_int_distribution<> height_dist(0, map.get_height() - 1);
        
        // Generate a random position until we find one that's within bounds
        std::pair<int, int> new_position;
        do {
            new_position = {width_dist(gen), height_dist(gen)};
        } while (!map.is_within_bounds(new_position));
        
        position_ = new_position;
        active_ = true;
    }
}

/**
 * @brief Consumes the food, making it inactive.
 * 
 * This method is called when the snake eats the food.
 */
void Food::consume() {
    active_ = false;
}

/**
 * @brief Checks if the food is currently active.
 * 
 * @return true if the food is active and visible, false otherwise
 */
bool Food::is_active() const {
    return active_;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return std::pair<int, int> The x, y coordinates of the food
 */
std::pair<int, int> Food::get_position() const {
    return position_;
}