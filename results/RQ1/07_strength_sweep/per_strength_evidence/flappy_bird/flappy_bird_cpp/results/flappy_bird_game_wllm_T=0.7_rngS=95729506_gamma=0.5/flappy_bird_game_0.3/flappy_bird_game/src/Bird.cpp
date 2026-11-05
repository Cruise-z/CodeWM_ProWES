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

// Default values for bird properties
const double kInitialPosition = 250.0;
const double kInitialVelocity = 0.0;
const double kGravity = 0.5;
const double kFlapStrength = -8.0;

Bird::Bird() : position_(kInitialPosition), velocity_(kInitialVelocity) {}

void Bird::flap() {
  velocity_ = kFlapStrength;
}

void Bird::fall() {
  velocity_ += kGravity;
  position_ += velocity_;
}