"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.
    
    The sequence creates a horizontal win for Player X on the ninth move.
    The game starts with Player X as the first player on a 15x15 board.
    
    Returns:
        CaroGame: The game state after executing the nine moves.
    """
    # Construct a new game with default settings (15x15 board, Player X first)
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    # Positions chosen to create a horizontal win for X on the ninth move
    moves = [
        (7, 0),  # X plays at (7, 0)
        (6, 0),  # O plays at (6, 0)
        (7, 1),  # X plays at (7, 1)
        (6, 1),  # O plays at (6, 1)
        (7, 2),  # X plays at (7, 2)
        (6, 2),  # O plays at (6, 2)
        (7, 3),  # X plays at (7, 3)
        (6, 3),  # O plays at (6, 3)
        (7, 4),  # X plays at (7, 4) - wins horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")