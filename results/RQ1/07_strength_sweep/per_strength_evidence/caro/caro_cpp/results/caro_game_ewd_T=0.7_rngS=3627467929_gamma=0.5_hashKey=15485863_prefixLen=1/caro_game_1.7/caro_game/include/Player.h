#ifndef TICTACTOE_PLAYER_H
#define TICTACTOE_PLAYER_H

class Player {
public:
    // Place a mark at the specified position
    // Position should be between 0 and 8 (inclusive)
    // Returns true if the move was valid, false otherwise
    bool place_mark(int position);
};

#endif // TICTACTOE_PLAYER_H