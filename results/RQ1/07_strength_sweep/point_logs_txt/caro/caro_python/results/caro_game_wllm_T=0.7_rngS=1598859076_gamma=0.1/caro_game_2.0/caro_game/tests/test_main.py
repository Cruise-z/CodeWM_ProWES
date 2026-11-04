"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
from caro.errors import GameOverError as InternalGameOverError
from caro.types import Player as InternalPlayer, Status as InternalStatus


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == InternalStatus.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify all moves were made by Player X
    for move in game.history():
        assert move.player == InternalPlayer.X
    
    # Verify the last move was at (7, 8)
    assert game.history()[-1].row == 7
    assert game.history()[-1].col == 8


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations when game is over."""
    game = run_demo()
    
    # Try to make another move after game is over - should raise GameOverError
    with pytest.raises(InternalGameOverError):
        game.move(0, 0)
    
    # Game state should remain unchanged
    assert game.status() == InternalStatus.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(0, 0)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make first 8 moves - no win expected
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7)]
    for row, col in moves:
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == InternalStatus.IN_PROGRESS
    
    # Make 9th move - this should result in a win
    game.move(7, 8)
    
    # Game should now be won by X
    assert game.status() == InternalStatus.X_WON
    assert game.winner() == InternalPlayer.X
    
    # History should contain all 9 moves
    assert len(game.history()) == 9
    assert game.history()[-1].row == 7
    assert game.history()[-1].col == 8
    assert game.history()[-1].player == InternalPlayer.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == InternalStatus.IN_PROGRESS
    
    # Current player should be first player (X)
    assert game.current_player() == InternalPlayer.X
    
    # Board should have correct size
    assert len(board_state) == 15
    assert len(board_state[0]) == 15