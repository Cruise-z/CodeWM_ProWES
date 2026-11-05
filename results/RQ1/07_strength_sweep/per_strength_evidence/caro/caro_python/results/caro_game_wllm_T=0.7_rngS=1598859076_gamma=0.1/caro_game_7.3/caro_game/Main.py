"""Entry point for the Caro game demonstration."""

from typing import List

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move demonstration sequence.

    Returns:
        The final game state afternine moves, which should end in X_WON.
    """
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical sequence: 9 horizontal moves by X
    # X plays positions: (7, 0) through (7, 8)
    horizontal_moves: List[tuple[int, int]] = [(7, i) for i in range(9)]
    
    for row, col in horizontal_moves:
        game.move(row, col)
    
    # Verify final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Print final status as required
    print(f"Status: {game.status().value}")
    
    return game


if __name__ == "__main__":
    run_demo()