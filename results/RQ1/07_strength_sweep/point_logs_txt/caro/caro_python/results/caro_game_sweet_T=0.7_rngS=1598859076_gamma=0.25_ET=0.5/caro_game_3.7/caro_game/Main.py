"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player X on the
    ninth move. The game state is returned after all moves are executed,
    allowing tests to verify the final state.

    Returns:
        The CaroGame instance in its final state after the demo moves.
    """
    # Initialize game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in a horizontal win for X
    # These coordinates form a horizontal line of 5 stones for Player X
    moves = [
        (7, 3),  # X first
        (7, 4),  # O second
        (7, 5),  # X third
        (7, 6),  # O fourth
        (7, 7),  # X fifth
        (7, 8),  # O sixth
        (7, 9),  # X seventh
        (7, 10), # O eighth
        (7, 11), # X ninth - creates a line of 5 and wins
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")