"""
Tests for the Caro game main entry point and core functionality.

This file contains pytest tests that verify:
- Runtime wiring: Main.py imports and runs correctly
- The canonical nine-move sequence results in X_WIN
- Validation precedence: GameOverError before other checks
- Invalid move validation for out-of-bounds and occupied cells
- Reset behavior restores clean initial state
- Proper error handling for end-game scenarios
"""

import pytest
from typing import Any

# Import from the main modules we're testing
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime wiring works and produces expected final state."""
    # Import and run the demo function
    demo_game = run_demo()
    
    # Verify final status is X_WON
    assert demo_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(demo_game.history()) == 9
    
    # Verify final board has X at (7, 8) 
    board_state = demo_game.board()
    assert board_state[7][8] == Player.X
    
    # Verify current player is still X (since game ended)
    assert demo_game.current_player() == Player.X


def test_validation_precedenceGameOverBeforeOtherChecks() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    # Create a game that will end in a win
    game = CaroGame()
    
    # Make 8 moves to setup a win condition on next move
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7)
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is still in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Now make a move to win
    game.move(7, 8)  # Should cause X to win
    
    # Verify game is now won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Try making another move after game ends - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)


def test_validation_precedenceOutOfBounds() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds moves during IN_PROGRESS."""
    # Start a game
    game = CaroGame()
    
    # Try to make an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row 15 is out of bounds on a 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column 15 is out of bounds on a 15x15 board
    
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    

def test_validation_precedenceOccupiedCell() -> None:
    """Test that InvalidMoveError is properly raised for occupied cells during IN_PROGRESS."""
    # Start a game
    game = CaroGame()
    
    # Make first move
    game.move(7, 0)  # X at (7, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    
    # Try to make a move to an already occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Try to put O on already occupied cell (7, 0)
        
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.board()[7][0] == Player.X
    assert game.current_player() == Player.O  # Still O's turn


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical sequence results in exactly nine moves with X victory."""
    # Start fresh game
    game = CaroGame()
    
    # Verify initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # The sequence for horizontal win
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)
    ]
    
    # Check each move along the way
    for i, (row, col) in enumerate(moves):
        # Verify we haven't won yet except on last move
        if i < 8:  # Not yet the winning move
            assert game.status() == Status.IN_PROGRESS
        else:  # The ninth move should result in win
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
        
        # Perform the actual move
        game.move(row, col)
        
        # Verify game state updated appropriately
        assert len(game.history()) == i + 1
        assert game.board()[row][col] == Player.X if i % 2 == 0 else Player.O
        
        # Current player should have switched appropriately
        if i < 8:
            expected_player = Player.O if i % 2 == 0 else Player.X
            assert game.current_player() == expected_player
        else:
            # On the winning move, player doesn't switch
            assert game.current_player() == Player.X


def test_reset_behavior_restores_initial_state() -> None:
    """Test that reset() restores the board to clean state."""
    # Start a game and play through a few moves
    original_game = CaroGame()
    
    # Make several moves to create some game state
    original_game.move(7, 0)  # X
    original_game.move(7, 1)  # O
    original_game.move(7, 2)  # X
    
    # Verify game has some state
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 3
    assert original_game.current_player() == Player.O
    
    # Now create a fresh game and reset the original
    reset_target = CaroGame()
    
    # Store original state for comparison
    initial_board = reset_target.board()
    initial_status = reset_target.status()
    initial_winner = reset_target.winner()
    initial_history = reset_target.history()
    initial_first_player = reset_target._first_player  # Access protected attribute for verification
    
    # Perform the reset operation
    original_game.reset()
    
    # Verify after reset
    assert original_game.status() == initial_status
    assert original_game.winner() == initial_winner
    assert len(original_game.history()) == len(initial_history)
    assert original_game.current_player() == initial_first_player
    
    # Board state should be fully reset
    reset_board = original_game.board()
    assert reset_board == initial_board  # The boards should compare equal
    
    # Verify history is cleared
    assert len(original_game.history()) == 0

    # Verify game is now IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS

    # Verify winner is None after reset
    assert original_game.winner() is None

    # Verify current player is first player
    assert original_game.current_player() == initial_first_player