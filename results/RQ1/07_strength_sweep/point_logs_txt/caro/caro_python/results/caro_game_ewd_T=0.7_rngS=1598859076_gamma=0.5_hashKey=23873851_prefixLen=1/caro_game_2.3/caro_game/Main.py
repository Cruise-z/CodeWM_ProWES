"""Runtime bootstrap executing the canonical nine-move demo and printing once.

This module serves as the entrypoint for the Caro game demonstration.
It constructs a CaroGame with default settings, executes the exact nine-move
canonical sequence that results in a horizontal X win, then prints the final
game status and exits.
"""

from caro import CaroGame, Player


def run_demo() -> CaroGame:
    """Execute the canonical nine-move horizontal X win scenario.

    Returns:
        The final CaroGame instance after executing all moves.
    """
    # Initialize game with default 15x15 board and X starting first
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move horizontal win sequence
    # These moves are chosen to create a horizontal line of 5 X's
    # on the 8th row (index 7) by placing X at positions:
    # (7, 3), (7, 4), (7, 5), (7, 6), (7, 7) for the first 5 moves
    # Then O plays at (7, 2) and (7, 8) to block or continue
    # Finally X plays at (7, 9) to complete the 5-in-a-row
    
    # Move 1: X places at (7, 3)
    game.move(7, 3)
    
    # Move 2: O places at (7, 2)
    game.move(7, 2)
    
    # Move 3: X places at (7, 4)
    game.move(7, 4)
    
    # Move 4: O places at (7, 8)
    game.move(7, 8)
    
    # Move 5: X places at (7, 5)
    game.move(7, 5)
    
    # Move 6: O places at (7, 1)
    game.move(7, 1)
    
    # Move 7: X places at (7, 6)
    game.move(7, 6)
    
    # Move 8: O places at (7, 0)
    game.move(7, 0)
    
    # Move 9: X places at (7, 7) - completes the horizontal line of 5
    game.move(7, 7)
    
    return game


if __name__ == "__main__":
    # Execute the demo
    final_game = run_demo()
    
    # Print final status as required by protocol
    print(f"Status: {final_game.status().value}")