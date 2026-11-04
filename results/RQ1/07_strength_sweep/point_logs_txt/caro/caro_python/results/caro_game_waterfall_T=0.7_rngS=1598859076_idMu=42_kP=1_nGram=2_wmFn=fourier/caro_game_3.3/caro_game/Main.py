"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence places X stones in a horizontal line to achieve a win
    on the ninth move. The game starts with Player.X as the first player
    and uses a 15x15 board.

    Returns:
        The CaroGame instance in its final state after the demo sequence.
    """
    # Initialize the game with default parameters
    game = CaroGame()
    
    # Define the canonical nine-move sequence for a horizontal win
    # These coordinates form a horizontal line of 5 stones for Player.X
    moves: List[tuple[int, int]] = [
        (7, 6),  # X first
        (7, 7),  # O second
        (7, 5),  # X third
        (7, 8),  # O fourth
        (7, 4),  # X fifth
        (7, 9),  # O sixth
        (7, 3),  # X seventh
        (7, 10), # O eighth
        (7, 2),  # X ninth - should win
    ]
    
    # Execute each move in sequence
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and capture the final state
    final_game = run_demo()
    
    # Print the status as requested
    print(f"Status: {final_game.status().name}")