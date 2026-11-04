"""Automated tests for the Caro game implementation.

This module contains protocol-level tests that verify:
- Runtime wiring and execution of the canonical demo
- Core game logic: validation precedence, canonical win, reset behavior
- Error handling for invalid moves and game-over scenarios
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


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
    
    # Verify board is not empty (at least the last move should be placed)
    board_state = final_game.board()
    assert board_state[0][4] == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win state
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - wins
    ]
    
    # Execute moves
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now in X_WON state
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Verify game state unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame()
    
    # Try to move outside board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS game."""
    game = CaroGame()
    
    # Make first move
    game.move(0, 0)
    
    # Try to move to same cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Try to move to adjacent cell (should work)
    game.move(0, 1)
    
    # Verify game state changed appropriately
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move horizontal win sequence works as expected."""
    game = CaroGame()
    
    # Sequence of moves that should result in X winning on the ninth move
    moves = [
        (0, 0),  # X first - no win
        (1, 0),  # O second - no win
        (0, 1),  # X third - no win
        (1, 1),  # O fourth - no win
        (0, 2),  # X fifth - no win
        (1, 2),  # O sixth - no win
        (0, 3),  # X seventh - no win
        (1, 3),  # O eighth - no win
        (0, 4),  # X ninth - creates horizontal line of 5, X wins
    ]
    
    # Execute moves one by one and check intermediate states
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check intermediate status (no win before ninth move)
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # Ninth move should result in X win
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.O)
    
    # Make several moves to change the game state
    moves = [
        (0, 0),
        (1, 0),
        (0, 1),
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset restored initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    assert all(cell is None for row in board_state for cell in row)
    
    # Verify we can make moves again
    game.move(0, 0)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS