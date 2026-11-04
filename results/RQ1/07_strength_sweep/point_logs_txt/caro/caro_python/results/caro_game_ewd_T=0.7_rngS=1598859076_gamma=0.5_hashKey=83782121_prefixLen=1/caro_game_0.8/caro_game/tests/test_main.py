"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine through
protocol-level testing. It ensures proper runtime wiring, validation precedence,
canonical win conditions, reset behavior, and error handling.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    # Import and run the demo function
    final_game = run_demo()
    
    # Verify the final state is a win for X
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X at position (7, 0)
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 0
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Play until game ends (X wins)
    moves = [
        (7, 3),  # X
        (7, 2),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 1),  # X
        (7, 8),  # O
        (7, 0),  # X - wins the game
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is now in a finished state
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Track game state after each move
    moves = [
        (7, 3),  # X - move 1
        (7, 2),  # O - move 2
        (7, 4),  # X - move 3
        (7, 5),  # O - move 4
        (7, 6),  # X - move 5
        (7, 7),  # O - move 6
        (7, 1),  # X - move 7
        (7, 8),  # O - move 8
        (7, 0),  # X - move 9 (should win)
    ]
    
    # Play first 8 moves, verify no win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the 9th move, should result in win
    game.move(7, 0)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the history has all 9 moves
    history = game.history()
    assert len(history) == 9
    for i, move in enumerate(history):
        assert move.row == moves[i][0]
        assert move.col == moves[i][1]
        if i % 2 == 0:  # X moves (even indices)
            assert move.player == Player.X
        else:  # O moves (odd indices)
            assert move.player == Player.O


def test_reset_behavior():
    """Test that reset returns game to initial clean state."""
    # Start with a game that has played some moves
    game = CaroGame()
    
    # Make several moves
    moves = [
        (0, 0),
        (1, 1),
        (2, 2),
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress with history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # X went first, so O is next
    
    # Reset the game
    game.reset()
    
    # Verify clean state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should be first player again
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]