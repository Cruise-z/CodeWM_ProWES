"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal win sequence.
    
    Returns:
        The final game state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence
    # Positions: (row, col) for X to win horizontally
    moves = [
        (7, 5),  # X first
        (8, 5),  # O second
        (7, 6),  # X third
        (8, 6),  # O fourth
        (7, 7),  # X fifth
        (8, 7),  # O sixth
        (7, 8),  # X seventh
        (8, 8),  # O eighth
        (7, 9),  # X ninth - wins!
    ]
    
    # Execute the sequence
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")