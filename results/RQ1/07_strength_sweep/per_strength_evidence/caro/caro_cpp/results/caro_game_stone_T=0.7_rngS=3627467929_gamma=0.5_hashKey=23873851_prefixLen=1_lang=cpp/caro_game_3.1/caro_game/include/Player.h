#ifndef PLAYER_H
#define PLAYER_H

class Player {
public:
    // Place a mark at the specified position
    // Position is expected to be in the range [0, 8] representing a 3x3 grid
    void place_mark(int position);
};

#endif // PLAYER_H