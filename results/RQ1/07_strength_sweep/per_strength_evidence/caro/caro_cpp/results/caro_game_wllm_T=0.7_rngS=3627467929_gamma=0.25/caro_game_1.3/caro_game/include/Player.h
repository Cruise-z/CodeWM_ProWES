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

// Forward declaration to avoid circular dependency
class Player {
 public:
  // Default constructor
  Player();

  // Default destructor
  ~Player();

  // Place a mark at the specified position
  // Parameters:
  //   position: integer representing the position on the board (0-8)
  // Returns:
  //   true if the move was valid, false otherwise
  bool place_mark(int position);
};

#endif  // INCLUDE_PLAYER_H_