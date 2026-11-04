"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence rules
- Canonical nine-move horizontal win scenario
- Reset behavior
- Error handling
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X


def test_validation_precedence():
    """Test that validation checks happen in correct order."""
    game = CaroGame(first_player=Player.X)
    
    # First, make a valid move
    game.move(7, 7)
    
    # Try to make another move - should succeed
    game.move(7, 8)
    
    # Now finish the game by making a winning move
    game.move(7, 6)  # This should put X in winning position
    game.move(7, 5)  # This should put X in winning position
    
    # At this point game should be over
    assert game.status() == Status.X_WON
    
    # Trying to make another move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)
    
    # Create a new game to test invalid moves
    game2 = CaroGame(first_player=Player.X)
    
    # Make a valid move
    game2.move(7, 7)
    
    # Try to make move outside bounds
    with pytest.raises(InvalidMoveError):
        game2.move(15, 7)  # Out of bounds
    
    # Try to make move on occupied cell
    with pytest.raises(InvalidMoveError):
        game2.move(7, 7)  # Already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves that leads to a win on the 9th move
    moves = [
        (7, 5),  # X - 1st move
        (7, 6),  # O - 2nd move
        (7, 4),  # X - 3rd move
        (7, 7),  # O - 4th move
        (7, 3),  # X - 5th move
        (7, 8),  # O - 6th move
        (7, 2),  # X - 7th move
        (7, 9),  # O - 8th move
        (7, 1),  # X - 9th move (wins)
    ]
    
    # Play first 8 moves
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play final move that should result in win
    game.move(*moves[8])
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history length
    assert len(game.history()) == 9
    
    # Verify last move in history
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 1
    assert last_move.player == Player.X


def test_reset_behavior():
    """Test that reset properly restores the game to initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 6)
    
    # Verify game is in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Reset the game
    game.reset()
    
    # After reset, game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Should be able to make moves again
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS


def test_game_over_error_raised_after_win():
    """Test that GameOverError is raised when trying to make moves after game ends."""
    game = CaroGame(first_player=Player.X)
    
    # Play until win
    moves = [
        (7, 5),
        (7, 6),
        (7, 4),
        (7, 7),
        (7, 3),
        (7, 8),
        (7, 2),
        (7, 9),
        (7, 1),
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be over now
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for invalid moves during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Make first move to start the game
    game.move(7, 7)
    
    # Try to make move outside bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)  # Row out of bounds
    
    # Try to make move outside bounds (negative)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 7)  # Row out of bounds
    
    # Try to make move on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Cell already occupied
    
    # Game should still be in progress after these failed attempts
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1  # Only one successful move