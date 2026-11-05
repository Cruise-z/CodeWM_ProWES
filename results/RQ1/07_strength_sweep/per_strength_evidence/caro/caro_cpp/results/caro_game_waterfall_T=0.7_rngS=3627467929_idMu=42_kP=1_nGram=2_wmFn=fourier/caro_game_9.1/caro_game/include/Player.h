#ifndef PLAYER_H
#define PLAYER_H

// Forward declaration to avoid circular dependencies
class Player {
public:
    // Constructor
    Player();
    
    // Destructor
    ~Player();
    
    // Place a mark on the board at the specified position
    // Returns true if the move was valid, false otherwise
    bool place_mark(int position);
};

#endif // PLAYER_H