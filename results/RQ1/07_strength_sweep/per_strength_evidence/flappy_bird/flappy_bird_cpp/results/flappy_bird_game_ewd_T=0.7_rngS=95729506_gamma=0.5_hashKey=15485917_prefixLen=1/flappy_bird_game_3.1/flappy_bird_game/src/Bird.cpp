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

#include "Bird.h"

Bird::Bird()
    : y_position_(kDefaultYPos),
      y_velocity_(kDefaultYVel) {}

void Bird::flap() {
  y_velocity_ = kFlapForce;
}

void Bird::fall() {
  y_velocity_ += kGravity;
  y_position_ += y_velocity_;
}

float Bird::get_y_position() const {
  return y_position_;
}

float Bird::get_y_velocity() const {
  return y_velocity_;
}