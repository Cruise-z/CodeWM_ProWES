"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that runtime wiring works correctly through Main.run_demo()."""
    # This test verifies the setup by running the demo
    # and confirming the expected outcome
    run_demo()


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence that results in a horizontal X win."""
    # Construct game with default 15x15 board and X as first player
    game = CaroGame()
    
    # Canonical nine-move sequence that leads to horizontal X win on ninth move
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins horizontally
    ]
    
    # Execute first eight moves, expecting IN_PROGRESS status
    for i, (row, col) in enumerate(moves[:-1]):  # Skip last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Execute ninth move to trigger win
    game.move(*moves[-1])
    
    # Verify final status
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other validations."""
    game = CaroGame()
    
    # Play moves until win
    moves_to_win = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins horizontally
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # At this point, game should be won, so any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Reset the game for the next part of the test
    game.reset()
    
    # Test InvalidMoveError for out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col
    
    # Reset the game for the next part of the test
    game.reset()
    
    # Test InvalidMoveError for occupied cell during an IN_PROGRESS game
    game.move(0, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Second move to same cell


def test_reset_behavior() -> None:
    """Test reset restores clean initial state."""
    game = CaroGame()
    
    # Play some moves
    game.move(0, 0)  # X
    game.move(0, 1)  # O
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert len(game.history()) == 0
    
    # Check that winner is reset
    assert game.winner() is None
    
    # Check that status is reset to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that current player is reset to first player
    assert game.current_player() == Player.X


def test_game_over_error_raised_after_win() -> None:
    """Test that GameOverError is raised appropriately after game ends in win."""
    game = CaroGame()
    
    # Play moves until win
    moves_to_win = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins horizontally
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # At this point, game should be won, so any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)