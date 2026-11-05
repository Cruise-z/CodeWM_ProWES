"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to produce a horizontal win for Player.X
    on the ninth move. This function performs exactly nine moves and
    returns the resulting game state.

    Returns:
        A CaroGame instance in X_WON state after nine moves.
    """
    # Construct a new game with default 15x15 board and X starting
    game = CaroGame(size=15, first_player=Player.X)

    # Execute the exact canonical nine-move sequence
    # These moves form a horizontal line for X, winning on the 9th move
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9), (6, 9), (7, 10)
    ]

    for row, col in moves:
        game.move(row, col)

    # Return the final state of the game
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")