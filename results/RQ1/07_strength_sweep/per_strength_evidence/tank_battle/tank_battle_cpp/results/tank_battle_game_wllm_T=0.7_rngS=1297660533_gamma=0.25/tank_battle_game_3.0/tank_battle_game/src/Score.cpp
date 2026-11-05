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

#include "Score.h"

// Constructor implementation
Score::Score() 
    : score_(0),
      destroyed_tanks_(0) {}

// Update method implementation
void Score::update() {
    // Increment score by a fixed amount (e.g., 100 points per tank destroyed)
    score_ += 100;
    
    // Increment destroyed tanks count
    destroyed_tanks_++;
}

// Get score method implementation
int Score::get_score() const {
    return score_;
}

// Get destroyed tanks count method implementation
int Score::get_destroyed_tanks() const {
    return destroyed_tanks_;
}