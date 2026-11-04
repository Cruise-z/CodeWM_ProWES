#ifndef PLAYER_H
#define PLAYER_H

// Forward declaration to avoid circular dependencies
class Player {
public:
    // Constructor
    Player();
    
    // Destructor
    ~Player();
    
    // Place a mark at the specified position
    // Returns true if placement was successful, false otherwise
    bool place_mark(int position);

private:
    // Player identifier (could be used for different strategies or tracking)
    int player_id_;
};

#endif // PLAYER_H