"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new Caro game with default 15x15 board and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X winning horizontally
    moves = [
        (7, 6),  # X first move
        (7, 7),  # O second move
        (7, 5),  # X third move
        (7, 8),  # O fourth move
        (7, 4),  # X fifth move
        (7, 9),  # O sixth move
        (7, 3),  # X seventh move
        (7, 10), # O eighth move
        (7, 2),  # X ninth move - this should result in X winning
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")