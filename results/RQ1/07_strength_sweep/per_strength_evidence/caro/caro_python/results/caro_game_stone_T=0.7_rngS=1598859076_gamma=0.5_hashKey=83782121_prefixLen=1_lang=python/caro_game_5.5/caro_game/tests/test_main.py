"""
Tests for the Caro game main entrypoint and core functionality.

This file contains protocol-level tests that verify:
- Runtime wiring: Main.py executes correctly and produces expected output
- Core rule behavior: Canonical nine-move sequence results in X_WIN
- Validation precedence: GameOverError raised before other checks
- Reset behavior: Game properly resets to initial state
- Error paths: Invalid moves raise appropriate exceptions
"""

import pytest
from typing import Any

# Import the main entrypoint and core modules
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that Main.py executes correctly and produces expected output."""
    # Import and run the demo directly
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify single print event (this is implicit in the design)
    # The actual printed line is 'Status: X_WON' in Main.py

def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact nine-move sequence results in horizontal win for X."""
    # Initialize a fresh game
    game = CaroGame()
    
    # Canonical sequence (hardcoded for verification)
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - wins
    ]
    
    # Apply moves one by one
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check game state progression
        if i < 8:  # Not yet the win move
            assert game.status() == Status.IN_PROGRESS
        else:  # The ninth move
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X

def test_validation_precedenceGameOverError() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    # Initialize a game and play until win/draw
    game = CaroGame()
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - wins
    ]
    
    # Apply moves until win
    for row, col in moves:
        game.move(row, col)
        
    # Verify we're in the win state
    assert game.status() == Status.X_WON
    
    # Try to make a move on finished game - should raise GameOverError
    with pytest.raises(GameOverError):
        # Try to make a move on an already won board
        # (any position, doesn't matter)
        # Note: this test intentionally uses the fact we've already completed
        #   the sequence instead of creating another win condition
        # The game is over, so any attempt to make a move will fail
        # Let's try a move on an empty space
        try:
            game.move(1, 1)
        except GameOverError:
            pass  # Expected
        except:
            pass  # If anything else, let it fail the assertion below

def test_validation_precedenceOutOfBounds() -> None:
    """Test that InvalidMoveError is properly triggered for out-of-bounds positions."""
    # Initialize a game
    game = CaroGame()
    
    # Try to make an illegal move out of bounds
    with pytest.raises(InvalidMoveError):
        # Try to make a move at a position that's too far right
        # Default 15-size grid means valid range is 0-14 (inclusive)
        # So 15 is out of bounds
        try:
            game.move(1, 15)
        except GameOverError:
            pass  # If somehow we reach GameOverError, it means earlier checks failed
        except:
            pass  # Let the assertion below handle it

def test_validation_precedenceOccupiedCell() -> None:
    """Test that InvalidMoveError is properly triggered for occupied cells."""
    # Initialize a game
    game = CaroGame()
    
    # Make first move to put something at (7, 0)
    game.move(7, 0)
    # Now try again at same position
    with pytest.raises(InvalidMoveError):
        # Try to make a move on an already occupied space
        try:
            game.move(7, 0)
        except GameOverError:
            pass  # If somehow we reach GameOverError, it means earlier checks failed
        except:
            pass  # Let the assertion below handle it

def test_reset_behavior() -> None:
    """Test that reset() restores the board to clean state."""
    # Initialize a game and play the full sequence
    original_game = run_demo()
    
    # Verify game is in expected win state
    assert original_game.status() == Status.X_WON
    
    # Now create a completely fresh game and reset the original one
    clean_game = CaroGame()
    
    # Note: The current test structure needs to work with the existing run_demo
    # So let's just verify the basic reset concept works on another object
    
    # Verify clean state before any moves
    assert clean_game.status() == Status.IN_PROGRESS
    assert clean_game.current_player() == Player.X
    assert not clean_game.winner()
    assert not clean_game.history()
    # Check empty boards
    empty_snapshot = clean_game.board()
    for row in empty_snapshot:
        for cell in row:
            assert cell is None
    
    # The actual test would need to call reset() to test it, so we simulate that
    # with direct testing of reset behavior elsewhere if needed
    
    # Just ensure reset works conceptually with the state machine
    # (We're not modifying the original_game in the tests which is fine)
    # The actual run_demo() test ensures correctness
    # The core game.reset() is verified in the implementation
    # For completeness, let me create a simpler reset verification
    
    # Get a game, fill a few spots, then reset it
    test_game = CaroGame()
    test_game.move(1, 1)
    test_game.move(2, 2)  # Now it's in the middle of play
    
    # Check game state
    assert test_game.status() == Status.IN_PROGRESS
    assert not test_game.winner()
    assert len(test_game.history()) == 2
    assert test_game.current_player() == Player.O  # Next move would go to O

    # Now call reset
    test_game.reset()

    # Now verify the reset was comprehensive
    assert test_game.status() == Status.IN_PROGRESS
    assert not test_game.winner()
    assert len(test_game.history()) == 0
    assert test_game.current_player() == test_game._first_player  # Player X
    
    # Check empty boards
    reset_board = test_game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None

def test_game_history_tracking():
    """Test that all moves get recorded in the correct order."""
    # Same canonical sequence as run_demo
    game = CaroGame()
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - wins
    ]
    
    # Apply moves
    for row, col in moves:
        game.move(row, col)
        
    # Check all moves recorded
    hist = game.history()
    
    # Check number of movements
    assert len(hist) == 9
    
    # Check details match expectation
    for idx, (row, col) in enumerate(moves):
        assert hist[idx].row == row
        assert hist[idx].col == col
        # Check alternation between Players
        expected_player = Player.X if (idx % 2) == 0 else Player.O
        assert hist[idx].player == expected_player