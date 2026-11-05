"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This is a deterministic demonstration of the game
    engine's behavior.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Initialize the game with default parameters
    game = CaroGame(size=15, first_player=Player.X)

    # Execute the canonical nine-move sequence
    # These moves form a horizontal line for Player X
    moves = [
        (7, 5),  # Player X
        (8, 5),  # Player O
        (7, 6),  # Player X
        (8, 6),  # Player O
        (7, 7),  # Player X
        (8, 7),  # Player O
        (7, 8),  # Player X
        (8, 8),  # Player O
        (7, 9),  # Player X - wins here
    ]

    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")