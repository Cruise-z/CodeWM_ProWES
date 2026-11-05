"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    This function performs exactly nine moves that result in a horizontal win
    for Player X on the ninth move. The game starts with Player X as the first
    player on a 15x15 board.

    Returns:
        The CaroGame instance in its final state after the demo sequence.
    """
    # Initialize game with default parameters
    game = CaroGame()
    
    # Define the canonical nine-move sequence for a horizontal win
    # These coordinates form a horizontal line of 5 stones for Player X
    moves: List[tuple[int, int]] = [
        (7, 5),  # X first
        (7, 6),  # O second
        (7, 4),  # X third
        (7, 7),  # O fourth
        (7, 3),  # X fifth
        (7, 8),  # O sixth
        (7, 2),  # X seventh
        (7, 9),  # O eighth
        (7, 1),  # X ninth - creates horizontal win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and capture the final state
    final_game = run_demo()
    
    # Print the status once as required
    print(f"Status: {final_game.status().value}")