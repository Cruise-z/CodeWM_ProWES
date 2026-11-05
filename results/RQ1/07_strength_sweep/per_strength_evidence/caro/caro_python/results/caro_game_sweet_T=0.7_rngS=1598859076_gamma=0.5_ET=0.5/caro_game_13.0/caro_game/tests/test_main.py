"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board reflects the expected state
    board_state = final_game.board()
    expected_board = [[Player.X, Player.X, Player.X, Player.X, Player.X] + [None] * 10] + [[None] * 15] * 14
    assert board_state == expected_board
    
    # Verify current player is still X (game ended)
    assert final_game.current_player() == Player.X
    
    # Verify winner is X
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    assert history[8].player == Player.X  # Last move was by X


def test_validation_precedence():
    """Test that validation checks happen in correct order."""
    game = CaroGame()
    
    # First, make a valid move
    game.move(0, 0)
    
    # Now try to make another move - should be valid
    game.move(0, 1)
    
    # After game ends (by win), trying to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 2)
    
    # Verify state didn't change after GameOverError
    assert game.status() == Status.X_WON
    assert len(game.history()) == 2


def test_invalid_move_errors():
    """Test invalid move errors are raised correctly."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test occupied cell move
    game.move(0, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Verify state unchanged after InvalidMoveError
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    

def test_canonical_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    # Start fresh game
    game = CaroGame()
    
    # Make first 8 moves without win
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Verify no win before ninth move
        assert game.status() == Status.IN_PROGRESS
    
    # Make winning move - ninth move
    game.move(0, 4)
    
    # Verify win occurs exactly on ninth move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset returns game to initial clean state."""
    # Start fresh game
    original_game = CaroGame()
    
    # Make some moves that result in a win
    game = CaroGame()
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Reset the game
    game.reset()
    
    # Verify state reset correctly
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    expected_empty = [[None] * 15] * 15
    assert board_state == expected_empty