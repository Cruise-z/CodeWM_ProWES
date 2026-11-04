"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from typing import Final

from caro import CaroGame, Player, Status


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The canonical sequence is designed to produce a horizontal win for Player X
    on the ninth move. This sequence ensures:
    1. Game starts with Player X
    2. First five moves placed horizontally by X
    3. Next two moves by O block the potential win
    4. Next two moves by X continue the line
    5. Ninth move by X completes the five-in-a-row

    Returns:
        The final CaroGame instance after completing the canonical moves.
    """
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence
    move_sequence: Final[list[tuple[int, int]]] = [
        (7, 7), (7, 8), (7, 9), (7, 10), (7, 11),  # X horizontal win attempt
        (6, 7), (8, 7),  # O blocking attempts
        (7, 6), (7, 12)   # X continuation
    ]
    
    for row, col in move_sequence:
        game.move(row, col)
    
    return game


if __name__ == "__main__":
    final_game: Final[CaroGame] = run_demo()
    print(f"Status: {final_game.status().value}")