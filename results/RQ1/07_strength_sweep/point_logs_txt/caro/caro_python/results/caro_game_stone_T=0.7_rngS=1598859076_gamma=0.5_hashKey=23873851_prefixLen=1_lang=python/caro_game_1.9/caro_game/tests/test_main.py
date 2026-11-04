"""Automated tests for the Caro game main module and core functionality.

This module contains protocol-level tests that verify:
- Runtime wiring: Main.py imports and executes correctly
- Core game logic: Validation precedence, canonical win, reset behavior
- Error handling: InvalidMoveError and GameOverError are properly raised
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py executes correctly and produces expected outcome."""
    # Import and run the demo from Main.py
    final_game = run_demo()
    
    # Verify the final game state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify the last move was at (7, 6) by Player.X
    last_move = history[-1]
    assert last_move.row == 7
    assert last_move.col == 6
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state
    game.move(7, 2)
    game.move(6, 2)
    game.move(7, 3)
    game.move(6, 3)
    game.move(7, 4)
    game.move(6, 4)
    game.move(7, 5)
    game.move(6, 5)
    game.move(7, 6)  # This should result in a win for X
    
    # Verify the game is now won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify the game state hasn't changed
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on occupied cell
    game.move(7, 7)  # First move should succeed
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to occupy same cell again


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves that results in a horizontal win on the 9th move
    moves = [
        (7, 2),  # X move
        (6, 2),  # O move
        (7, 3),  # X move
        (6, 3),  # O move
        (7, 4),  # X move
        (6, 4),  # O move
        (7, 5),  # X move
        (6, 5),  # O move
        (7, 6),  # X move - completes 5 in a row horizontally
    ]
    
    # Play moves one by one
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check game state before the 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        else:
            # After 9th move, X should have won
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Verify history matches expected moves
    history = game.history()
    assert len(history) == 9
    for i, move in enumerate(history):
        expected_row, expected_col = moves[i]
        assert move.row == expected_row
        assert move.col == expected_col
        assert move.player == (Player.X if i % 2 == 0 else Player.O)


def test_reset_behavior():
    """Test that the reset method restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves to change the game state
    game.move(7, 2)
    game.move(6, 2)
    game.move(7, 3)
    
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify the game is reset to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None