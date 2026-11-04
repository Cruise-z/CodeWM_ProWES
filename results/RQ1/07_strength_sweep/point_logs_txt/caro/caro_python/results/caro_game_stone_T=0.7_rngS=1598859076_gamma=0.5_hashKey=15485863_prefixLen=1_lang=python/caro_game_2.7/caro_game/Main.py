"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to create a horizontal win for Player.X on the ninth move.
    This function performs exactly nine moves, validates the expected outcome, and
    ensures the game ends with X_WON status.

    Returns:
        The final CaroGame instance after completing the canonical sequence.
    """
    # Create a new game with default size (15) and Player.X starting
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal win by X
    # These coordinates are chosen to create a continuous line of 5 X's horizontally
    moves: List[tuple[int, int]] = [
        (7, 5), (8, 5), (7, 6), (8, 6), (7, 7),
        (8, 7), (7, 8), (8, 8), (7, 9)
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Verify that the game ended with X winning
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    return game


if __name__ == "__main__":
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Print the final status as a single line
    print(f"Status: {final_game.status().value}")