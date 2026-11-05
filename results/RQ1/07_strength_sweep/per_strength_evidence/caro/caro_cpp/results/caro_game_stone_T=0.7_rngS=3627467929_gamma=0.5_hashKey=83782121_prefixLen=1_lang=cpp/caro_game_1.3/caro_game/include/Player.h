#ifndef PLAYER_H
#define PLAYER_H

// Forward declaration to avoid circular dependencies
class Player {
public:
    // Place a mark at the specified position
    // Position should be between 0 and 8 (inclusive)
    void place_mark(int position);
    
    // Default constructor
    Player() = default;
    
    // Default destructor
    ~Player() = default;
};

#endif // PLAYER_H