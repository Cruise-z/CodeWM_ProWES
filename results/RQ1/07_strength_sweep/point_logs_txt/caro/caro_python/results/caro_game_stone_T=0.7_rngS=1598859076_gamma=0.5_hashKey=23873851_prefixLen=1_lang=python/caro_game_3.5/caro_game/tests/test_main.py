"""Test suite for the Caro game main entrypoint and core functionality.

This module verifies the behavior of the canonical demo sequence,
validation precedence, win conditions, reset behavior, and error handling
through protocol-level tests.
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify the final game state is a win for X
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the move history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify the last move was at (7, 8) by Player.X
    last_move = history[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X
    
    # Verify board reflects the final state
    board = final_game.board()
    assert board[7][8] == Player.X  # The winning move
    assert board[7][7] == Player.O  # The previous move
    assert board[7][0] == Player.X  # The first move in the win chain


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state for X
    moves = [(7, 3), (7, 4), (7, 2), (7, 5), (7, 1), (7, 6), (7, 0), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # The next move should result in a win for X at (7, 8)
    game.move(7, 8)
    
    # Verify the game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError before any other checks
    with pytest.raises(GameOverError):
        game.move(7, 9)
    
    # Verify the game state is unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds (row -1)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to move out-of-bounds (col 15 on 15x15 board)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Try to move on occupied cell
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy the same cell
    
    # Verify the game state is unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical sequence results in a win on the ninth move."""
    # Start fresh game
    game = CaroGame(first_player=Player.X)
    
    # The exact canonical moves that produce a horizontal X win on ninth move
    moves = [
        (7, 3),  # X first
        (7, 4),  # O second
        (7, 2),  # X third
        (7, 5),  # O fourth
        (7, 1),  # X fifth
        (7, 6),  # O sixth
        (7, 0),  # X seventh
        (7, 7),  # O eighth
        (7, 8),  # X ninth - completes five in a row
    ]
    
    # Verify no win before ninth move
    for i, (row, col) in enumerate(moves[:-1]):  # All but the last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
        
    # The ninth move should result in a win for X
    game.move(7, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start fresh game
    game = CaroGame(first_player=Player.X)
    
    # Make several moves to establish some game state
    moves = [(7, 3), (7, 4), (7, 2), (7, 5), (7, 1)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game state is in progress with a history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    assert game.current_player() == Player.O  # Since X started and made 3 moves
    
    # Reset the game
    game.reset()
    
    # Verify the game is restored to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should be first player again
    assert game.board() == [[None] * 15 for _ in range(15)]  # Empty board
    
    # Verify we can make moves again
    game.move(7, 7)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS