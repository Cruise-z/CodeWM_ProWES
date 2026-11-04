"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence places X in positions (7, 0) through (7, 8) to create a
    horizontal win for X on the ninth move.

    Returns:
        The game state after the demo execution.
    """
    # Initialize game with default 15x15 board and X starting
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence to achieve horizontal win for X
    moves: List[tuple[int, int]] = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
                                   (7, 5), (7, 6), (7, 7), (7, 8)]
    
    # Execute moves
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Run the demo and print the final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")