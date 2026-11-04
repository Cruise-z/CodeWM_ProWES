"""Automated tests verifying the Caro game runtime wiring and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Verify runtime wiring and the canonical nine-move horizontal win."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was at (0, 4) by Player.X
    last_move = final_game.history()[-1]
    assert last_move.row == 0
    assert last_move.col == 4
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and let it end in a win
    game = CaroGame(first_player=Player.X)
    
    # Make moves to create a horizontal win for X
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    game.move(1, 1)  # O
    game.move(0, 2)  # X
    game.move(1, 2)  # O
    game.move(0, 3)  # X
    game.move(1, 3)  # O
    game.move(0, 4)  # X - wins
    
    # Verify game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (beyond board size)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test move on occupied cell
    game.move(0, 0)  # X plays first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to play on same cell


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    # Create a game and make some moves to change its state
    game = CaroGame(first_player=Player.X)
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    
    # Reset the game
    game.reset()
    
    # Verify board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify current player is back to first player
    assert game.current_player() == Player.X
    
    # Verify winner is None
    assert game.winner() is None