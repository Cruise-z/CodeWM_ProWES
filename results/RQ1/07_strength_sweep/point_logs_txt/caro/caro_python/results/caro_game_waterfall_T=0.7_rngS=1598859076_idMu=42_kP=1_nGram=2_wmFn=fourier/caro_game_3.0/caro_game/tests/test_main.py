"""Automated tests for the Caro game main module and core functionality."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() executes the canonical sequence correctly."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly nine moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was at (7, 8) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until win
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if the position is valid and in-bounds, GameOverError takes precedence
    with pytest.raises(GameOverError):
        game.move(0, 1)
    
    # And even if the position is occupied, GameOverError still applies
    with pytest.raises(GameOverError):
        game.move(7, 0)


def test_invalid_moves_during_progress() -> None:
    """Test that InvalidMoveError is properly raised for various invalid conditions during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to reuse the same position
    
    # Ensure game state remains unchanged after failed moves
    assert game.current_player() == Player.O  # Should still be O's turn
    assert game.status() == Status.IN_PROGRESS  # Should still be in progress


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in a horizontal win for X on the 9th move."""
    # Set up the base game
    game = CaroGame(first_player=Player.X)
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8)]
    
    # Play first eight moves and check state
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # All should be in-progress and no win yet
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        if i < 7:  # First seven moves
            # Check correct current player alternation
            assert game.current_player() == (Player.X if i % 2 == 0 else Player.O)
    
    # Now play the 9th move that should cause X to win
    game.move(7, 8)
    
    # Check final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify all moves in history
    expected_history = [Move(row, col, Player.X if i % 2 == 0 else Player.O) for i, (row, col) in enumerate(moves)]
    actual_history = game.history()
    assert actual_history == expected_history


def test_reset_behavior() -> None:
    """Test that reset() restores game to initial clean state."""
    # Start and play a game
    game = CaroGame(first_player=Player.X)
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Ensure game is over
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Check reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    
    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None