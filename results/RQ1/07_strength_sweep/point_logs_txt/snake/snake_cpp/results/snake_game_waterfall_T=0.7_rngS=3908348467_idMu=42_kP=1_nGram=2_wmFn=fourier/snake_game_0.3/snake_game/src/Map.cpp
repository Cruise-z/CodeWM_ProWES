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

#include "Map.h"
#include <algorithm>

Map::Map()
    : width_(20),
      height_(20) {
}

Map::Map(int width, int height)
    : width_(std::max(1, width)),
      height_(std::max(1, height)) {
}

Dimensions Map::GetBounds() const {
  return {width_, height_};
}

bool Map::IsWithinBounds(Position position) const {
  auto bounds = GetBounds();
  return (position.x >= 0 && position.x < bounds.width &&
          position.y >= 0 && position.y < bounds.height);
}