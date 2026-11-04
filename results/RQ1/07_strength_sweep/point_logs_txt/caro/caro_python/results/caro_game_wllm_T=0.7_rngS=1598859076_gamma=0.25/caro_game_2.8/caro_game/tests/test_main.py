"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final state is X_WON
    assert game.status() == Status.X_WON
    
    # Verify history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify final player is X (winner)
    assert game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = run_demo()
    
    # Game should be over (X_WON) now
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Create a new game to test in-progress validations
    new_game = CaroGame()
    
    # Test out-of-bounds move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        new_game.move(15, 0)
    
    # Test occupied cell raises InvalidMoveError
    new_game.move(0, 0)  # Make first move
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Moves 1-8: Set up the board pattern
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
        (7, 4),  # O - prevents blocking
    ]
    
    # Play first 8 moves, should be IN_PROGRESS
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move - should result in a win for X
    game.move(7, 12)  # X - completes horizontal 5-in-a-row
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history has all 9 moves
    assert len(game.history()) == 9
    
    # Check last move was correctly recorded
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 12
    assert last_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to initial clean state."""
    # Start with a completed game
    game = run_demo()
    
    # Reset the game
    game.reset()
    
    # Verify board is empty (all None)
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify no winner
    assert game.winner() is None
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify current player is first player (X)
    assert game.current_player() == Player.X
    
    # Verify board is properly reinitialized with same size
    assert len(board_state) == 15
    assert len(board_state[0]) == 15