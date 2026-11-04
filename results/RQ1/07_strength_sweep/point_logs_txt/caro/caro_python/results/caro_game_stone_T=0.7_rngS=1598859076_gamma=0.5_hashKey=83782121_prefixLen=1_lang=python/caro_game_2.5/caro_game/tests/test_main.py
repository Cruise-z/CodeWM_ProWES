"""Automated tests for the Caro game implementation.

This file contains protocol-level tests that verify:
1. Runtime wiring: Main.py imports and runs correctly
2. Core game behaviors: validation precedence, canonical win, reset behavior
3. Error handling: GameOverError and InvalidMoveError usage
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py runs correctly and produces expected final state."""
    # Import and run the demo from Main.py
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board is not empty (should have 9 moves placed)
    board_state = final_game.board()
    assert any(cell is not None for row in board_state for cell in row)


def test_validation_precedence():
    """Test that GameOverError is raised before other validations."""
    game = CaroGame(first_player=Player.X)
    
    # Make 9 moves to create a win for X
    moves = [
        (7, 0), (6, 0), (7, 1), (6, 1), (7, 2),
        (6, 2), (7, 3), (6, 3), (7, 4)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for invalid moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make a move outside the board (positive indices)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    # Try to make a move on an occupied cell
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in a win on the 9th move."""
    # Start fresh game
    game = CaroGame(first_player=Player.X)
    
    # The sequence that leads to win on 9th move
    moves = [
        (7, 0),  # X places at (7, 0)
        (6, 0),  # O places at (6, 0)
        (7, 1),  # X places at (7, 1)
        (6, 1),  # O places at (6, 1)
        (7, 2),  # X places at (7, 2)
        (6, 2),  # O places at (6, 2)
        (7, 3),  # X places at (7, 3)
        (6, 3),  # O places at (6, 3)
        (7, 4),  # X places at (7, 4) - wins!
    ]
    
    # Check game state before each move
    for i, (row, col) in enumerate(moves):
        # Verify game is still in progress except after last move
        if i < len(moves) - 1:
            assert game.status() == Status.IN_PROGRESS
            
        # Make the move
        game.move(row, col)
        
        # Verify game is still in progress until the last move
        if i < len(moves) - 1:
            assert game.status() == Status.IN_PROGRESS
        else:
            # The 9th move should result in a win for X
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
            # Verify the correct positions are occupied
            expected_moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4)]
            for r, c in expected_moves:
                assert game.board()[r][c] == Player.X


def test_reset_behavior():
    """Test that reset restores the game to initial state."""
    # Start fresh game and play some moves
    game = CaroGame(first_player=Player.X)
    initial_status = game.status()
    initial_current_player = game.current_player()
    initial_winner = game.winner()
    initial_history = game.history()
    
    # Make several moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == initial_status
    assert game.current_player() == initial_current_player
    assert game.winner() == initial_winner
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    assert all(cell is None for row in board_state for cell in row)