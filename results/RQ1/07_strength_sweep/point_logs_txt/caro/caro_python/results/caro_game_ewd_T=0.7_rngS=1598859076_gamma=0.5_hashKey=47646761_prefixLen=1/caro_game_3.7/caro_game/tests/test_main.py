"""
Automated tests for the Caro game implementation.

These tests verify the runtime wiring, core rules, validation precedence,
canonical nine-move horizontal win, and reset behavior of the CaroGame engine.
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py correctly wires up the canonical demo."""
    game = run_demo()
    
    # Verify the final status is X_WON as expected from the canonical sequence
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X


def test_validation_precedence():
    """Test that GameOverError takes precedence over other validations."""
    game = CaroGame()
    
    # Complete the canonical sequence to win
    moves = [
        (7, 6), (7, 5), (7, 7), (7, 4), 
        (7, 8), (7, 3), (7, 9), (7, 2), 
        (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError,
    # even if the coordinates are valid and unoccupied
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied moves."""
    game = CaroGame()
    
    # Out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Place the first stone to start the game
    game.move(7, 7)
    
    # Trying to place on an occupied cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Verify game state remains unchanged
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Execute the canonical sequence step-by-step
    moves = [
        (7, 6),  # X places at (7, 6)
        (7, 5),  # O places at (7, 5)
        (7, 7),  # X places at (7, 7)
        (7, 4),  # O places at (7, 4)
        (7, 8),  # X places at (7, 8)
        (7, 3),  # O places at (7, 3)
        (7, 9),  # X places at (7, 9)
        (7, 2),  # O places at (7, 2)
        (7, 10), # X places at (7, 10) - wins here
    ]
    
    # Verify no win after first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Final move should result in a win for X
    game.move(moves[-1][0], moves[-1][1])
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to initial clean state."""
    game = CaroGame()
    
    # Perform some moves to establish state
    moves = [
        (7, 6), (7, 5), (7, 7)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify we've made moves and have a current player and status
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Verify board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None