#ifndef PLAYER_H
#define PLAYER_H

class Player {
public:
    // Place a mark at the specified position
    // @param position The position where the mark should be placed (0-8 for a 3x3 board)
    void place_mark(int position);
};

#endif // PLAYER_H