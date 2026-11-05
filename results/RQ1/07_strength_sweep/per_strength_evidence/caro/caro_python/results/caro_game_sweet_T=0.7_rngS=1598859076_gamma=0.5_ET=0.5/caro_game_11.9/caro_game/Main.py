"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence is designed to produce a horizontal win for Player.X
    on the ninth move. This demonstrates the core game mechanics 
    including move validation, win detection, and state transitions.
    
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for X
    # Positions: (row, col) pairs for horizontal win
    moves = [
        (7, 5),  # X
        (7, 6),  # O   
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - wins here
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")