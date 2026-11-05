"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First, make a few moves to progress the game
    game.move(7, 5)
    game.move(8, 5)
    game.move(7, 6)
    game.move(8, 6)
    game.move(7, 7)
    game.move(8, 7)
    game.move(7, 8)
    game.move(8, 8)
    
    # Now make a move that should result in a win for X
    game.move(7, 9)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    # Test move on occupied cell
    game.move(7, 5)
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Start with a fresh game
    game = CaroGame(first_player=Player.X)
    
    # These are the exact moves from the canonical sequence
    moves = [
        (7, 5), (8, 5),  # O moves
        (7, 6), (8, 6),  # O moves
        (7, 7), (8, 7),  # O moves
        (7, 8), (8, 8),  # O moves
        (7, 9),          # X wins here
    ]
    
    # Play the first 8 moves, checking that no one wins
    for i, (row, col) in enumerate(moves[:-1]):  # All except last move
        game.move(row, col)
        # Check that game is still in progress
        assert game.status() == Status.IN_PROGRESS
        # Check that the right players moved
        if i % 2 == 0:
            # X's turn (even indices in moves list)
            assert game.current_player() == Player.X
        else:
            # O's turn (odd indices in moves list)
            assert game.current_player() == Player.O

    # Make the 9th move which should result in X winning
    game.move(7, 9)  # X places at (7, 9) to complete the line
    
    # Check final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Current player should be X (since the game is over, this is arbitrary)
    # But we know it was X's turn when they won


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    original_game = CaroGame(first_player=Player.X)
    
    # Make several moves to put the game in a non-initial state
    original_game.move(7, 5)
    original_game.move(8, 5)
    original_game.move(7, 6)
    original_game.move(8, 6)
    original_game.move(7, 7)
    original_game.move(8, 7)
    original_game.move(7, 8)
    original_game.move(8, 8)
    # X wins on the 9th move
    original_game.move(7, 9)
    
    # Verify the game is in a finished state
    assert original_game.status() == Status.X_WON
    assert original_game.winner() == Player.X
    assert len(original_game.history()) == 9
    
    # Reset the game
    original_game.reset()
    
    # Check that everything is back to the initial state
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert len(original_game.history()) == 0
    assert original_game.current_player() == Player.X  # First player restored
    # Board should be empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None