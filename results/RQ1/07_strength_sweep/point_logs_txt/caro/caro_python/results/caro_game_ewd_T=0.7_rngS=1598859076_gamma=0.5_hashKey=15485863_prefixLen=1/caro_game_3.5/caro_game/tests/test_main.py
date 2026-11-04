"""Automated tests verifying the runtime wiring and core behaviors of the Caro game.

This file tests the canonical nine-move sequence, validation precedence,
reset behavior, and error paths as specified in the design documentation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was at (7, 8) by Player.X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame(first_player=Player.X)
    
    # Play until X wins
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)  # X wins here
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over (X_WON)
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError (not InvalidMoveError)
    with pytest.raises(GameOverError):
        game.move(7, 9)
    
    # Play a fresh game and test InvalidMoveError for out-of-bounds
    game.reset()
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in horizontal X win on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves without winning
    for i in range(8):
        row, col = (7, i)
        game.move(row, col)
        # Should remain IN_PROGRESS after first 8 moves
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move that causes X to win horizontally
    game.move(7, 8)  # Should cause X to win
    
    # Final status should be X_WON
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores the game to initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves to change state
    game.move(7, 0)
    game.move(7, 1)
    
    # Verify game isn't in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify state is back to initial
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.board() == [[None] * 15 for _ in range(15)]


def test_error_paths():
    """Test various error paths for invalid moves."""
    game = CaroGame(first_player=Player.X)
    
    # Test InvalidMoveError for occupied cell
    game.move(7, 0)
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Already occupied
    
    # Test InvalidMoveError for out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row


def test_game_over_error_precedes_other_validations():
    """Ensure GameOverError is raised even before bound checking when game over."""
    game = CaroGame(first_player=Player.X)
    
    # Play until win
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)  # X wins here
    ]
    for row, col in moves:
        game.move(row, col)
    
    assert game.status() == Status.X_WON
    
    # Should fail with GameOverError before even checking bounds
    with pytest.raises(GameOverError):
        game.move(10, 10)


def test_import_and_api_compatibility():
    """Ensure imports work correctly and public API is accessible."""
    from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
    
    # Test we can instantiate and use the core classes
    game = CaroGame()
    assert game.status() == Status.IN_PROGRESS
    
    # Test enums
    assert Player.X.value == "X"
    assert Player.O.value == "O"
    assert Status.IN_PROGRESS.value == "IN_PROGRESS"
    assert Status.X_WON.value == "X_WON"
    assert Status.O_WON.value == "O_WON"
    assert Status.DRAW.value == "DRAW"
    
    # Test Move construction
    move = Move(7, 8, Player.X)
    assert move.row == 7
    assert move.col == 8
    assert move.player == Player.X