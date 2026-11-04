#ifndef PLAYER_H
#define PLAYER_H

// Forward declaration to avoid circular dependencies
class Player {
public:
    // Constructor
    Player() = default;
    
    // Destructor
    ~Player() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Player(const Player&) = delete;
    Player& operator=(const Player&) = delete;
    
    // Place a mark at the specified position
    // Returns true if placement was successful, false otherwise
    bool place_mark(int position);
};

#endif // PLAYER_H