"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal win for Player X on the ninth move.
    The game starts with Player X as the first player on a 15x15 board.
    
    Returns:
        CaroGame: The game state after executing the nine moves.
    """
    # Construct a new game with default settings (15x15 board, X starts)
    game = CaroGame()
    
    # Canonical nine-move sequence that results in a horizontal X win
    # These coordinates are chosen to create a horizontal line of 5 X's
    # starting from row 7, column 0, extending to column 4
    moves = [
        (7, 0),  # X plays at (7, 0)
        (8, 0),  # O plays at (8, 0)
        (7, 1),  # X plays at (7, 1)
        (8, 1),  # O plays at (8, 1)
        (7, 2),  # X plays at (7, 2)
        (8, 2),  # O plays at (8, 2)
        (7, 3),  # X plays at (7, 3)
        (8, 3),  # O plays at (8, 3)
        (7, 4),  # X plays at (7, 4) - completes horizontal line of 5, X wins
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    # Return the final game state
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status once as required
    print(f"Status: {final_game.status().value}")