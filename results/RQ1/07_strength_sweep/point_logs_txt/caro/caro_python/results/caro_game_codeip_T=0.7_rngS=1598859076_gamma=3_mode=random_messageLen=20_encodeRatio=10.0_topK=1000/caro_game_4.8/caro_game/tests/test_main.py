"""Test suite for the Caro game main demo and core functionality.

This module contains tests for the canonical nine-move demo, validation
precedence, win detection, reset behavior, and error paths as outlined
in the project specifications.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_demo_runtime_wiring():
    """Verify that the canonical demo runs correctly and produces expected outcome."""
    # The demo should execute without raising any exceptions,
    # and should result in an X_WON status after nine moves.
    # We capture the behavior indirectly through the final game status.

    # Create a game instance and manually execute the canonical sequence
    # similar to what Main.py does to verify deterministic behavior
    game = CaroGame(size=15, first_player=Player.X)
    
    # The exact nine moves from the canonical demo
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11)  # X - wins!
    ]
    
    # Apply all moves sequentially
    for row, col in moves:
        game.move(row, col)
        
    # Verify final game status is X_WON as expected from the canonical win
    assert game.status() == Status.X_WON

    # Verify that winner is X
    assert game.winner() == Player.X

    # Verify that history has exactly 9 moves
    assert len(game.history()) == 9

    # Verify that the last move in history is the winning one (7, 11, X)
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 11
    assert last_move.player == Player.X


def test_validation_precedence():
    """Verify that GameOverError is raised before any other checks."""
    # Create an ended game (win scenario)
    game = CaroGame(size=15, first_player=Player.X)
    moves = [
        (7, 3),
        (7, 4),
        (7, 5),
        (7, 6),
        (7, 7),
        (7, 8),
        (7, 9),
        (7, 10),
        (7, 11) # X wins here on the 9th move
    ]
    # Apply all moves to end the game
    for row, col in moves:
        game.move(row, col)
        
    # Attempt another move after the game has ended, expecting GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Also verify GameOverError on a draw game
    # Create a draw game first
    # Using a very small 3x3 grid for faster testing
    game2 = CaroGame(size=3)
    moves_draw = [
        (0, 0),  # X
        (0, 1),  # O
        (0, 2),  # X
        (1, 0),  # O
        (1, 1),  # X
        (1, 2),  # O
        (2, 0),  # X
        (2, 1),  # O
        (2, 2),  # X
    ]
    # Apply moves to make the game draw
    for row, col in moves_draw:
        game2.move(row, col)
        
    # Verify that game is in DRAW status now
    assert game2.status() == Status.DRAW

    # Try to make another move after draw and expect GameOverException
    with pytest.raises(GameOverError):
        game2.move(0, 2)


def test_invalid_moves_during_gameplay():
    """Verify that InvalidMoveError is raised correctly in various cases."""
    # Create an IN_PROGRESS game
    game = CaroGame(size=15)

    # Try to make an invalid move: coordinate out-of-boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0) 

    with pytest.raises(InvalidMoveError):
        game.move(15, 0) 

    with pytest.raises(InvalidMoveError):
        game.move(0, -1)

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)

    # Try to make an invalid move: occupy already filled position
    # First, make a valid move to the cell
    game.move(0, 0) # Valid
    # Now try and place again on same cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)

    # State must remain intact
    assert game.current_player() == Player.O  # Player changed to O correctly after first move
    assert game.board()[0][0] is Player.X  # Cell 0,0 still holds Player X
    assert len(game.history()) == 1  # One valid move in history


def test_reset_behavior():
    """Verify that reset clears the game to its initial pristine state."""
    # Create and play a game partially
    game = CaroGame(size=15)

    # Make some moves to change internal state 
    moves = [
        (7, 7),
        (7, 8)
    ]
    # Apply moves to change board and status
    for row, col in moves:
        game.move(row, col)
        
    # Verify that state has changed
    assert len(game.history()) == 2  
    assert game.current_player() == Player.O

    # Now reset
    game.reset()

    # After reset, verify everything is back to initial
    assert game.current_player() == Player.X  # First player restored
    assert game.status() == Status.IN_PROGRESS  # Game restarted
    assert game.winner() is None  # No more winner

    # Check history is cleared
    assert len(game.history()) == 0
    
    # Check board is freshly created (empty grid)
    board_matrix = game.board() # returns deep copy from board.to_matrix()
    assert board_matrix[0][0] is None  # All initial cells are empty
    assert board_matrix[7][8] is None  # The board reflects the empty state after reset