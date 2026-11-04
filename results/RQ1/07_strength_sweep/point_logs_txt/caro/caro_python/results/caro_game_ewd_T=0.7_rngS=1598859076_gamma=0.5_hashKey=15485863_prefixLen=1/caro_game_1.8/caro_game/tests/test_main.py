"""Automated tests verifying the Caro game runtime wiring and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Verify runtime wiring and the canonical nine-move horizontal win."""
    # Execute the canonical demo sequence
    final_game = run_demo()
    
    # Assert final status is X_WON as expected from the nine-move sequence
    assert final_game.status() == Status.X_WON
    
    # Verify the game board shows the expected configuration
    board = final_game.board()
    assert board[7][0] == Player.X  # The ninth move that created the win
    assert board[7][1] == Player.X
    assert board[7][2] == Player.X
    assert board[7][3] == Player.X
    assert board[7][4] == Player.X
    assert board[7][5] == Player.O
    assert board[7][6] == Player.O
    assert board[7][7] == Player.O
    assert board[7][8] == Player.O
    
    # Confirm the history contains exactly nine moves
    assert len(final_game.history()) == 9
    
    # Validate that the last move in history is the winning move
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 0
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WON
    
    # Attempting to make another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Row is negative
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row exceeds board size
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Col is negative
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Col exceeds board size
    
    # Test occupied cell
    game.move(7, 7)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to play on the same spot


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = run_demo()  # Start with a completed game
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be the first player
    assert game.current_player() == Player.X
    
    # Make sure we can still make moves after reset
    game.move(7, 7)
    assert game.board()[7][7] == Player.X