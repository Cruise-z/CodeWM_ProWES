#ifndef PLAYER_H
#define PLAYER_H

// Forward declaration to avoid circular dependency
class Board;

class Player {
public:
    // Place a mark on the board at the specified position
    // Returns true if the move was valid, false otherwise
    bool place_mark(int position);
    
    // Constructor
    Player();
    
    // Destructor
    ~Player();
};

#endif // PLAYER_H