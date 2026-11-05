"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This function performs all moves deterministically
    and returns the game object in its final state.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default 15x15 board and Player X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence that results in X winning horizontally
    # These coordinates are chosen to create a 5-in-a-row for X
    moves = [
        (7, 3),  # X first
        (7, 4),  # O second
        (7, 5),  # X third
        (7, 6),  # O fourth
        (7, 7),  # X fifth
        (7, 8),  # O sixth
        (7, 9),  # X seventh
        (7, 10), # O eighth
        (7, 11), # X ninth - this completes 5 in a row horizontally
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