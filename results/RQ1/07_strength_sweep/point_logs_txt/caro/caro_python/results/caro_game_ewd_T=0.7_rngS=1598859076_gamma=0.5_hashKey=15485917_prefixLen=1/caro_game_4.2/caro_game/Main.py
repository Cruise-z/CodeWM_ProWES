"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to result in a horizontal X win on the ninth move.
    This is a deterministic demo for protocol compliance testing.
    
    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Initialize game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for X
    # Move positions are hardcoded for determinism
    moves = [
        (7, 4),  # X
        (7, 3),  # O  
        (7, 6),  # X
        (7, 5),  # O
        (7, 8),  # X
        (7, 7),  # O
        (7, 10), # X
        (7, 9),  # O
        (7, 11), # X - wins horizontal
    ]
    
    # Execute each move
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demo and get final game state
    final_game = run_demo()
    
    # Print the final status as required by protocol
    print(f"Status: {final_game.status().value}")