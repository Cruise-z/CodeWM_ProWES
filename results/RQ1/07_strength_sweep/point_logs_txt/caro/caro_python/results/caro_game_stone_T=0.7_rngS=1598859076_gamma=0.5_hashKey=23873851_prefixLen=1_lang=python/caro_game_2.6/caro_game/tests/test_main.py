"""Automated tests for the Caro game implementation.

This module contains pytest-based tests that verify:
- Runtime wiring and basic functionality
- Validation precedence behavior
- Canonical nine-move horizontal win scenario
- Reset functionality
- Error path handling
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify the game ended in a win for X
    assert final_game.status() == Status.X_WON
    
    # Verify the move history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 8
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    assert board_state[7][8] == Player.X  # The winning move
    assert board_state[7][0] == Player.X  # First move in sequence
    assert board_state[7][7] == Player.X  # Eighth move in sequence


def test_validation_precedence():
    """Test that validation precedence is maintained: GameOverError before other validations."""
    game = CaroGame()
    
    # Play until game ends
    for col in range(8):
        game.move(7, col)
    game.move(7, 8)  # This should result in a win for X
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify state is unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test move on occupied cell
    game.move(0, 0)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell
    
    # Verify state is unchanged
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win():
    """Test the specific canonical sequence that leads to a horizontal win on the 9th move."""
    game = CaroGame()
    
    # Play first 8 moves (X in a horizontal line)
    for col in range(8):
        game.move(7, col)
        # Verify no win occurs before 9th move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == col + 1
    
    # Play 9th move to win
    game.move(7, 8)
    
    # Verify win state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.O)
    
    # Play some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should be O's turn after X's first move
    assert len(game.history()) == 2
    
    # Perform reset
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should be first player again
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None