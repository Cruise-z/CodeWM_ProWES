"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
from caro.errors import GameOverError as InternalGameOverError
from caro.types import Player as InternalPlayer, Status as InternalStatus


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the game has a non-empty history
    assert len(final_game.history()) == 9
    
    # Verify the last move in history was made by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 8


def test_validation_precedence():
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make some valid moves to get to a mid-game state
    game.move(0, 0)  # X plays
    game.move(1, 1)  # O plays
    
    # Try to make another move - this should succeed
    game.move(2, 2)  # X plays
    
    # Now try an invalid move due to out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 15)  # Invalid: out of bounds
    
    # Try an invalid move due to occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Invalid: cell already occupied
    
    # Now, end the game by making a winning move
    game.move(3, 3)  # X plays
    game.move(4, 4)  # O plays
    game.move(5, 5)  # X plays
    game.move(6, 6)  # O plays
    game.move(7, 7)  # X plays (creates win)
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    
    # Trying to make another move should now raise GameOverError
    with pytest.raises(GameOverError):
        game.move(8, 8)  # Should raise GameOverError since game is over


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make first eight moves - no win expected yet
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7)]
    for row, col in moves:
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move that should result in a win
    game.move(7, 8)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain exactly 9 moves
    assert len(game.history()) == 9
    
    # Last move should be (7, 8) by X
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 8


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Play some moves to change the game state
    game.move(0, 0)  # X
    game.move(1, 1)  # O
    game.move(2, 2)  # X
    
    # Verify game is not in initial state anymore
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Since X went first
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # After reset, game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should be first player again
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be empty and fresh
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_error_paths():
    """Test various error conditions."""
    game = CaroGame()
    
    # Test GameOverError when trying to make a move after game is over
    # First, make a winning move to end the game
    game.move(0, 0)  # X
    game.move(1, 1)  # O
    game.move(2, 2)  # X
    game.move(3, 3)  # O
    game.move(4, 4)  # X wins
    
    # At this point, game should be won by X
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(5, 5)
    
    # Test InvalidMoveError for out-of-bounds
    game2 = CaroGame()
    
    # Move just outside board boundaries should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game2.move(0, -1)  # Invalid col
    
    with pytest.raises(InvalidMoveError):
        game2.move(15, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game2.move(0, 15)  # Invalid col
    
    # Test InvalidMoveError for occupied cell
    game3 = CaroGame()
    
    # Make one move
    game3.move(0, 0)  # X
    # Try to occupy the same cell again
    with pytest.raises(InvalidMoveError):
        game3.move(0, 0)  # Invalid: already occupied