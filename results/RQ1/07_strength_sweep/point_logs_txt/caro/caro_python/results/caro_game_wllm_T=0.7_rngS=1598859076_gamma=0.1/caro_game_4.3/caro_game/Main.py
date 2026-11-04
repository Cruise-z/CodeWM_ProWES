"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal win for Player X
    on the ninth move. This function performs no input/output beyond
    constructing the game and printing the final status.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical sequence: Player X places stones horizontally
    # Positions: (7, 0) through (7, 8) for X
    moves: List[tuple[int, int]] = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
                                   (7, 5), (7, 6), (7, 7), (7, 8)]
    
    for row, col in moves:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    # Execute demo and print final status
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")