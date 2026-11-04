"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths for invalid moves
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_demo():
    """Test that the canonical demo runs correctly and produces expected outcome."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the current player is still X (should not have changed after win)
    assert final_game.current_player() == Player.X
    
    # Verify winner is X
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in a won game
    
    # Attempting to make a move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Creating a new game and making an invalid move should raise InvalidMoveError
    new_game = CaroGame()
    
    # Test out of bounds move
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        new_game.move(15, 0)
    
    # Test occupied cell
    new_game.move(0, 0)  # Make first move
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 0)  # Try to overwrite


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in a win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence that leads to horizontal win for X
    moves = [
        (7, 4), (8, 4), (7, 5), (8, 5),
        (7, 6), (8, 6), (7, 7), (8, 7),
        (7, 8)  # This should complete the line
    ]
    
    # Play first 8 moves, checking game remains in progress
    for i, (row, col) in enumerate(moves[:-1]):  # All but last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Make the ninth move - this should result in a win for X
    game.move(*moves[-1])  # Last move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = run_demo()  # Start with a won game
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert len(game.history()) == 0
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be first player (X)
    assert game.current_player() == Player.X
    
    # The game should be playable again
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1