"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player X on the ninth move.
    Returns:
        The game state after completing the nine moves.
    """
    # Create a new game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal X win
    # Positions chosen to create a horizontal line of 5 stones
    moves = [
        (7, 4),  # X first
        (7, 5),  # O second
        (7, 3),  # X third
        (7, 6),  # O fourth
        (7, 2),  # X fifth
        (7, 7),  # O sixth
        (7, 1),  # X seventh
        (7, 8),  # O eighth
        (7, 0),  # X ninth - wins horizontally
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")