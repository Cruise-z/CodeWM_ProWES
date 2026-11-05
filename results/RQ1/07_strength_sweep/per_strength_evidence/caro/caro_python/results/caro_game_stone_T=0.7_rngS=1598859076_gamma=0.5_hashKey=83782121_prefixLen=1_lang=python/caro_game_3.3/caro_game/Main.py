"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    Returns:
        The CaroGame instance in its final state after nine moves.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move horizontal win sequence for Player X
    # These coordinates represent a horizontal line of 5 X's starting at (7, 0)
    moves = [
        (7, 0),  # X move 1
        (7, 1),  # O move 1
        (7, 2),  # X move 2
        (7, 3),  # O move 2
        (7, 4),  # X move 3
        (7, 5),  # O move 3
        (7, 6),  # X move 4
        (7, 7),  # O move 4
        (7, 8),  # X move 5 - wins the game
    ]
    
    # Execute moves in sequence
    for row, col in moves:
        game.move(row, col)
        
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")