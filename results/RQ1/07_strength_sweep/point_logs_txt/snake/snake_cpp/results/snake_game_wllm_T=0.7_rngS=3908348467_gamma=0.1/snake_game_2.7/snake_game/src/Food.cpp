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
#include <stdexcept>

Food::Food()
    : position_(0, 0),
      exists_(false),
      rng_(std::random_device{}()) {
}

void Food::generate(const Map& map) {
    if (!exists_) {
        // Create a uniform distribution for generating random positions
        std::uniform_int_distribution<int> x_dist(0, map.get_width() - 1);
        std::uniform_int_distribution<int> y_dist(0, map.get_height() - 1);
        
        // Generate random position until we find one that doesn't collide with snake
        Point new_position;
        bool valid_position = false;
        
        while (!valid_position) {
            new_position = Point(x_dist(rng_), y_dist(rng_));
            
            // Check if the new position is within bounds and doesn't collide with snake
            if (map.is_within_bounds(new_position) && 
                !map.check_snake_collision(new_position, Snake())) {
                valid_position = true;
            }
        }
        
        position_ = new_position;
        exists_ = true;
    }
}

Point Food::consume() {
    if (!exists_) {
        throw std::runtime_error("Cannot consume non-existent food");
    }
    
    Point consumed_position = position_;
    exists_ = false;
    return consumed_position;
}

Point Food::get_position() const {
    if (!exists_) {
        throw std::runtime_error("Food does not exist");
    }
    return position_;
}

bool Food::exists() const {
    return exists_;
}