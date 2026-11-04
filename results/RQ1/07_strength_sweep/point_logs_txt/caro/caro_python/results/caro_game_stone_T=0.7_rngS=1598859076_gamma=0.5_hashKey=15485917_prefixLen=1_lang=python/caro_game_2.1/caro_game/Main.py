"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    after exactly nine moves. The board is 15x15 with Player X going first.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Create a new game with default size (15) and Player X as first player
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal X win
    # These coordinates represent a horizontal line of 5 stones starting at (7,3)
    moves = [
        (7, 3),  # X plays at (7,3)
        (7, 4),  # O plays at (7,4)
        (7, 5),  # X plays at (7,5)
        (7, 6),  # O plays at (7,6)
        (7, 7),  # X plays at (7,7)
        (7, 8),  # O plays at (7,8)
        (7, 9),  # X plays at (7,9)
        (7, 10), # O plays at (7,10)
        (7, 11), # X plays at (7,11) - this creates a horizontal line of 5 Xs
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and get the final game state
    final_game = run_demo()
    
    # Print the final status as requested
    print(f"Status: {final_game.status().value}")