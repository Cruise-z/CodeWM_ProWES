"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence creates a horizontal win for Player X on the ninth move.
    Prints the final game status and exits.

    Returns:
        The CaroGame instance in its final state after the demo sequence.
    """
    # Create a new game with default settings
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    # Moves are designed to create a horizontal line of 5 X's on the first row
    moves = [
        (0, 0), (1, 0), (0, 1), (1, 1), (0, 2),
        (1, 2), (0, 3), (1, 3), (0, 4)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Print the final status
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()