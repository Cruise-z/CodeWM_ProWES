"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    after exactly nine moves, starting with Player X as the first player.

    Returns:
        The CaroGame instance in its final state after the demo sequence.
    """
    # Construct game with default 15x15 board and Player X as first player
    game = CaroGame(first_player=Player.X)

    # Canonical nine-move sequence that results in a horizontal win for X
    # These coordinates are chosen to create a line of 5 X's horizontally
    moves = [
        (7, 4),  # X first
        (7, 5),  # O second
        (7, 3),  # X third
        (7, 6),  # O fourth
        (7, 2),  # X fifth
        (7, 7),  # O sixth
        (7, 1),  # X seventh
        (7, 8),  # O eighth
        (7, 0),  # X ninth - completes horizontal line of 5
    ]

    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)

    return game


if __name__ == "__main__":
    # Run the demo sequence
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")