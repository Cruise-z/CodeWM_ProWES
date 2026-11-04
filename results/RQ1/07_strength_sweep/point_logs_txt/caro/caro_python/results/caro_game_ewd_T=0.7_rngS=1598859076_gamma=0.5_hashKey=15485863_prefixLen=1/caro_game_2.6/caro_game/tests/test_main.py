"""Automated tests verifying the Caro game runtime wiring and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Verify runtime wiring and the canonical nine-move horizontal win."""
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Assert that the final status is X_WON as expected
    assert final_game.status() == Status.X_WON
    
    # Verify the board reflects the final state
    board = final_game.board()
    assert board[7][7] == Player.X  # First X in the sequence
    assert board[7][11] == Player.X  # Last X that causes the win
    
    # Confirm the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Validate that the last move in history is the winning move
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 11
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and win it
    game = CaroGame()
    # Make moves to create a win scenario
    game.move(7, 7)  # X plays
    game.move(6, 6)  # O plays
    game.move(7, 8)  # X plays
    game.move(6, 7)  # O plays
    game.move(7, 9)  # X plays
    game.move(6, 8)  # O plays
    game.move(7, 10) # X plays
    game.move(6, 9)  # O plays
    game.move(7, 11) # X plays - wins!
    
    # At this point, the game should be over with X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 12)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 7)
    
    # Test out-of-bounds move (beyond board size)
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)  # Board is 15x15, so valid indices are 0-14
    
    # Test move on already occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Should fail as it's already occupied


def test_reset_behavior() -> None:
    """Test that reset behavior correctly restores the initial game state."""
    # Start with a fresh game
    game = CaroGame()
    
    # Perform some moves to change the state
    game.move(7, 7)  # X plays
    game.move(6, 6)  # O plays
    game.move(7, 8)  # X plays
    
    # Verify that the game now has a history and is not in initial state
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Next player should be O
    
    # Reset the game
    game.reset()
    
    # After reset, the board should be empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert len(game.history()) == 0
    
    # Game status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be reset to first player (X)
    assert game.current_player() == Player.X
    
    # Winner should be None
    assert game.winner() is None