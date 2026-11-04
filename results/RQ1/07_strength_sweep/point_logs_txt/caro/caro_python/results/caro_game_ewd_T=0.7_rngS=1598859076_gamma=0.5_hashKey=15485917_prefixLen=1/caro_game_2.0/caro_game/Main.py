"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player

def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win sequence.
    
    Returns:
        The final game state after nine moves.
    """
    # Create a new game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for X
    # These moves form a horizontal line of 5 stones for X
    moves = [
        (7, 6),  # X: row 7, col 6
        (6, 6),  # O: row 6, col 6
        (7, 7),  # X: row 7, col 7
        (6, 7),  # O: row 6, col 7
        (7, 8),  # X: row 7, col 8
        (6, 8),  # O: row 6, col 8
        (7, 9),  # X: row 7, col 9
        (6, 9),  # O: row 6, col 9
        (7, 10), # X: row 7, col 10 - completes 5 in a row horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game

if __name__ == "__main__":
    # Run the demo and print the final game status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")