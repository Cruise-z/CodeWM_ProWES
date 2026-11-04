#ifndef PLAYER_H
#define PLAYER_H

class Player {
public:
    // Place a mark at the specified position
    // Returns true if the move was valid, false otherwise
    bool place_mark(int position);
};

#endif // PLAYER_H