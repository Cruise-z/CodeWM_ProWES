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

Food::Food() : position_{-1, -1}, exists_(false) {}

void Food::Generate(Position position) {
  position_ = position;
  exists_ = true;
}

bool Food::Consume() {
  if (!exists_) {
    return false;
  }
  
  exists_ = false;
  return true;
}

Position Food::GetPosition() const {
  return position_;
}

bool Food::Exists() const {
  return exists_;
}