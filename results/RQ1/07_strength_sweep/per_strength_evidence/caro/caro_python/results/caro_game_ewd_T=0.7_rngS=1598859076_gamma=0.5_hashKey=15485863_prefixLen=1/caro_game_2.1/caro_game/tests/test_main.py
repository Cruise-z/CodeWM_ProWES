"""Automated tests verifying the Caro game runtime wiring and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Verify runtime wiring and the canonical nine-move horizontal win."""
    # Import and run the demo to get the final game state
    final_game = run_demo()
    
    # Assert that the final status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly nine moves
    assert len(final_game.history()) == 9
    
    # Validate that the last move in history is the winning move (7, 8) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Verify validation precedence: GameOverError before other checks."""
    game = CaroGame()
    
    # Make moves to reach a win state for X
    game.move(7, 0)  # X
    game.move(6, 0)  # O
    game.move(7, 1)  # X
    game.move(6, 1)  # O
    game.move(7, 2)  # X
    game.move(6, 2)  # O
    game.move(7, 3)  # X
    game.move(6, 3)  # O
    game.move(7, 4)  # X - wins!
    
    # At this point, the game should be over with X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError before any other validation
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_invalid_move_errors() -> None:
    """Verify InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (beyond board size)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test move on occupied cell
    game.move(7, 7)  # Valid first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to play on the same cell


def test_reset_behavior() -> None:
    """Verify the reset behavior correctly restores the initial state."""
    # Start with a fresh game and perform some moves
    game = CaroGame()
    game.move(7, 0)  # X plays
    game.move(7, 1)  # O plays
    
    # Store the state before reset
    board_before = game.board()
    history_before = game.history()
    status_before = game.status()
    winner_before = game.winner()
    current_player_before = game.current_player()
    
    # Reset the game
    game.reset()
    
    # After reset, the board should be empty
    board_after = game.board()
    for row in board_after:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert game.history() == []
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be restored to first player (X)
    assert game.current_player() == Player.X
    
    # The game should be in the same initial state
    assert game.board() == board_before
    assert game.history() == history_before
    assert game.status() == status_before
    assert game.winner() == winner_before
    assert game.current_player() == current_player_before