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

#ifndef INCLUDE_PLAYER_H_
#define INCLUDE_PLAYER_H_

#include <vector>
#include <cstdint>

class Player {
 public:
  Player();
  ~Player();

  // Place a mark at the specified position
  void place_mark(std::int32_t position);

  // Get the marks placed by this player
  const std::vector<std::int32_t>& get_marks() const;

 private:
  std::vector<std::int32_t> marks_;
};

#endif  // INCLUDE_PLAYER_H_