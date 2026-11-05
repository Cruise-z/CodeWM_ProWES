"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to produce a horizontal win for Player X
    on the ninth move. This function performs exactly nine moves as
    defined by the specification, then returns the game object.

    Returns:
        A CaroGame instance in the final state after nine moves.
    """
    # Construct the game with default size 15 and X as first player
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal win
    # These coordinates represent a horizontal line of 5 in the middle row
    moves = [
        (7, 5),  # X places at (7,5)
        (6, 5),  # O places at (6,5)
        (7, 6),  # X places at (7,6)
        (6, 6),  # O places at (6,6)
        (7, 7),  # X places at (7,7)
        (6, 7),  # O places at (6,7)
        (7, 8),  # X places at (7,8)
        (6, 8),  # O places at (6,8)
        (7, 9),  # X places at (7,9) - wins here
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and obtain the final game state
    final_game = run_demo()
    
    # Print the final status as required
    print(f"Status: {final_game.status().value}")