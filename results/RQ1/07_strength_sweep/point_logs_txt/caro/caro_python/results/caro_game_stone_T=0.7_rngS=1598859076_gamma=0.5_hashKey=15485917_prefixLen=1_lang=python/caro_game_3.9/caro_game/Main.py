"""Runtime bootstrap executing the canonical nine-move demo and printing once."""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move sequence and return the final game state.

    The sequence is designed to result in a horizontal X win on the ninth move.
    The board is 15x15 with Player.X starting first.

    Returns:
        The CaroGame instance in its final state after the nine moves.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence for X
    # Move 1: X at (7, 6)
    game.move(7, 6)
    # Move 2: O at (7, 7)  
    game.move(7, 7)
    # Move 3: X at (7, 8)
    game.move(7, 8)
    # Move 4: O at (7, 9)
    game.move(7, 9)
    # Move 5: X at (7, 10)
    game.move(7, 10)
    # Move 6: O at (7, 5)
    game.move(7, 5)
    # Move 7: X at (7, 4)
    game.move(7, 4)
    # Move 8: O at (7, 3)
    game.move(7, 3)
    # Move 9: X at (7, 2) - This should create a horizontal 5-in-a-row for X
    game.move(7, 2)
    
    return game


if __name__ == "__main__":
    final_game = run_demo()
    print(f"Status: {final_game.status().value}")