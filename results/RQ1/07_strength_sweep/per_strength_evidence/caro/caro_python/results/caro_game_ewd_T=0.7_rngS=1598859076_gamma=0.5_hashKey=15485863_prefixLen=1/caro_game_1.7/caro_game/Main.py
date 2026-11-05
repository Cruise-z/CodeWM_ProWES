"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player.X on the ninth move.
    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default settings
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # Positions chosen to create a horizontal win for X on the 9th move
    moves = [
        (7, 6),  # X first move
        (7, 7),  # O second move
        (7, 5),  # X third move
        (7, 8),  # O fourth move
        (7, 4),  # X fifth move
        (7, 9),  # O sixth move
        (7, 3),  # X seventh move
        (7, 10), # O eighth move
        (7, 2),  # X ninth move - creates a horizontal win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")