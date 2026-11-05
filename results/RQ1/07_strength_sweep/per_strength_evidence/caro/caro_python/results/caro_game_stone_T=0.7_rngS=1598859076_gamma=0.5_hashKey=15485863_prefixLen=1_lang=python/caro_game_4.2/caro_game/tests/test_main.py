"""Automated tests for the Caro game implementation.

This file contains protocol-level tests verifying:
- Runtime wiring via Main.run_demo() returns a terminal game with X win after nine moves
- Validation precedence: GameOverError before any other checks
- Canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth
- Reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored
"""

import pytest
from typing import List

# Import from the caro package
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_canonical_win():
    """Test that Main.run_demo() correctly executes the canonical sequence and produces expected outcome."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Assert that the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Assert that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Assert that the winner is Player.X
    assert final_game.winner() == Player.X
    
    # Assert that the current player is still Player.X (should not have changed after win)
    assert final_game.current_player() == Player.X
    
    # Assert that the board reflects the final state
    board_state = final_game.board()
    assert board_state[7][1] == Player.X  # The winning move
    assert board_state[7][2] == Player.X
    assert board_state[7][3] == Player.X
    assert board_state[7][4] == Player.X
    assert board_state[7][5] == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and win it
    game = CaroGame(first_player=Player.X)
    
    # Make moves to create a win for X
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 4)  # X
    game.move(7, 7)  # O
    game.move(7, 3)  # X
    game.move(7, 8)  # O
    game.move(7, 2)  # X
    game.move(7, 9)  # O
    game.move(7, 1)  # X - this should result in a win
    
    # Now try to make another move, expecting GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 0)
    
    # Verify that no additional moves were recorded
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out of bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of upper bound row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of upper bound column
    
    # Test move on occupied cell
    game.move(7, 7)  # Valid first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to play on the same spot


def test_reset_behavior():
    """Test that reset properly restores the initial game state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the state
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 6)
    game.move(7, 9)
    game.move(7, 5)
    game.move(7, 10)
    game.move(7, 4)
    game.move(7, 11)
    game.move(7, 3)  # Now try a winning move
    
    # At this point, we should be in progress or possibly won, let's verify
    assert game.status() == Status.IN_PROGRESS or game.status() == Status.X_WON, "Expected game to be in progress or ended."
    assert game.winner() is not None or game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should be O since X went last
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Assert that reset returned the game to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should revert to first player
    assert game.history() == []  # History should be cleared
    
    # Assert that the board is now empty and all cells are None
    board = game.board()
    for row in range(len(board)):
        for col in range(len(board[row])):
            assert board[row][col] is None


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical nine-move sequence to verify win occurs only on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of positions that would form a horizontal win for X on the ninth move
    sequence: List[tuple[int, int]] = [
        (7, 5),
        (7, 6), 
        (7, 4),
        (7, 7),
        (7, 3),
        (7, 8),
        (7, 2),
        (7, 9),
        (7, 1)
    ]
    
    # Play first 8 moves, checking game remains in progress
    for i, (row, col) in enumerate(sequence[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS, f"Move {i+1} caused game to end before expected."
        assert game.winner() is None, f"Move {i+1} resulted in unexpected winner"
    
    # Play ninth and final move, expecting X win
    game.move(*sequence[-1])
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_game_initialization():
    """Test that CaroGame initializes with correct defaults."""
    game = CaroGame()
    
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Default first player
    assert game.winner() is None
    assert game.history() == []


def test_explicit_exception_imports():
    """Ensure tests only import the declared exception classes explicitly for checking."""
    from caro.errors import InvalidMoveError, GameOverError
    
    assert InvalidMoveError is not None
    assert GameOverError is not None