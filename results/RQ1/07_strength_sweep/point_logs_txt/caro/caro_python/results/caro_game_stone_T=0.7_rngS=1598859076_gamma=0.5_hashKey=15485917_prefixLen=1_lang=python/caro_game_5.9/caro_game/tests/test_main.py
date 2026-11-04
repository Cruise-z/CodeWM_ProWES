"""Automated tests for the Caro game runtime and core behavior.

These tests cover:
- Runtime wiring: Main.py imports and executes correctly
- Canonical nine-move horizontal win scenario
- Validation precedence (GameOverError before other checks)
- Reset behavior restores clean initial state
- Error handling for InvalidMoveError conditions
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring_and_canonical_win():
    """Test that the canonical demo runs correctly and ends with X_WON."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Check board shows the expected configuration
    board_state = final_game.board()
    assert board_state[7][3] == Player.X  # First move
    assert board_state[7][4] == Player.X  # Third move
    assert board_state[7][5] == Player.X  # Fifth move
    assert board_state[7][6] == Player.X  # Seventh move
    assert board_state[7][7] == Player.X  # Ninth move (completed win)
    
    # Ensure no O stone was placed in the winning line
    assert board_state[6][3] is None  # Second row, same column
    assert board_state[6][4] is None  # Second row, same column
    assert board_state[6][5] is None  # Second row, same column
    assert board_state[6][6] is None  # Second row, same column

def test_validation_precedence():
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until game ends
    game.move(7, 3)
    game.move(6, 3)
    game.move(7, 4)
    game.move(6, 4)
    game.move(7, 5)
    game.move(6, 5)
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)  # This should complete a win for X
    
    assert game.status() == Status.X_WON
    
    # Try to make another move - this should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 8)
        
    # Validate game state unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_out_of_bounds():
    """Test invalid move raises InvalidMoveError for out-of-bound positions."""
    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 3)  # Valid initial move
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    with pytest.raises(InvalidMoveError):
        game.move(15, 3)  # Out-of-bound row index
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Out-of-bound column index
    with pytest.raises(InvalidMoveError):
        game.move(-1, 3)  # Negative row index
    with pytest.raises(InvalidMoveError):
        game.move(7, -1)  # Negative column index
         
    # Validate game remains unchanged
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O


def test_invalid_move_occupied_cell():
    """Test invalid move raises InvalidMoveError for occupied cells."""  
    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 3)  # Valid initial move
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    # Try to place on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)  # Cell already occupied
        
    # Validate game remains unchanged
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O


def test_canonical_win_sequence():
    """Test the exact canonical moves result in a win at the right moment."""
    game = CaroGame(size=15, first_player=Player.X)
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    # Play through exactly nine moves
    game.move(7, 3)  # Move 1
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.move(6, 3)  # Move 2
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    game.move(7, 4)  # Move 3
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.move(6, 4)  # Move 4
    assert len(game.history()) == 4
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    game.move(7, 5)  # Move 5
    assert len(game.history()) == 5
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.move(6, 5)  # Move 6
    assert len(game.history()) == 6
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    game.move(7, 6)  # Move 7
    assert len(game.history()) == 7
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.move(6, 6)  # Move 8
    assert len(game.history()) == 8
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    game.move(7, 7)  # Move 9 - Should trigger X win
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert game.current_player() == Player.X  # No toggling after win


def test_reset_behavior():
    """Test that reset restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None

    # Play a couple moves
    game.move(7, 3)
    game.move(6, 3)
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None

    # Now reset
    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Game board should be completely cleared
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None