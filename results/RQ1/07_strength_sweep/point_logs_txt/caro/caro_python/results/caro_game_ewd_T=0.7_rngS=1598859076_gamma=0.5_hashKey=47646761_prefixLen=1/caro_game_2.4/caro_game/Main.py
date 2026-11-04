"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This function performs the exact sequence and
    returns the game object in its final state.

    Returns:
        A CaroGame instance in its final state after nine moves.
    """
    # Create a new game with default size (15) and X as first player
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for a horizontal win by X
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 1
        (7, 4),  # X move 2
        (7, 7),  # O move 2
        (7, 3),  # X move 3
        (7, 8),  # O move 3
        (7, 2),  # X move 4
        (7, 9),  # O move 4
        (7, 1),  # X move 5 (winning move)
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the canonical demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")