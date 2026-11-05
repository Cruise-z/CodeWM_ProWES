"""Automated tests for the Caro game main entrypoint and core functionality."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    final_game = run_demo()
    
    # Verify the final game state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Check that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was the winning move
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state
    game.move(7, 3)  # X
    game.move(7, 4)  # O
    game.move(7, 2)  # X
    game.move(7, 5)  # O
    game.move(7, 1)  # X
    game.move(7, 6)  # O
    game.move(7, 0)  # X
    game.move(7, 7)  # O
    game.move(7, 8)  # X - wins
    
    # Verify the game is now in a completed state
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify the state didn't change
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size
    
    # Try to move to occupied cell
    game.move(7, 7)  # X
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to place on occupied cell
    
    # Verify state didn't change
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical sequence results in a win on the 9th move."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves that leads to a win
    moves: List[tuple[int, int]] = [
        (7, 3),  # X move
        (7, 4),  # O move
        (7, 2),  # X move
        (7, 5),  # O move
        (7, 1),  # X move
        (7, 6),  # O move
        (7, 0),  # X move
        (7, 7),  # O move
        (7, 8),  # X move - this should result in a win
    ]
    
    # Play through each move and verify game state
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # After first 8 moves, should be in progress
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        # On 9th move, should be won by X
        else:
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X

            # Verify the correct move was recorded
            assert len(game.history()) == 9
            assert game.history()[-1].row == 7
            assert game.history()[-1].col == 8
            assert game.history()[-1].player == Player.X


def test_reset_behavior() -> None:
    """Test that reset clears the board and resets game state properly."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to establish game state
    game.move(7, 3)  # X
    game.move(7, 4)  # O
    
    # Verify we have a history and are in progress
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    
    # Take a snapshot of board to compare after reset
    original_board = game.board()
    
    # Perform reset
    game.reset()
    
    # Verify board is cleared (no stones, all None)
    new_board = game.board()
    for row in new_board:
        for cell in row:
            assert cell is None
            
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify state is restored
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Verify board dimensions are intact
    assert len(new_board) == 15
    assert len(new_board[0]) == 15
    
    # Verify the original and new boards differ
    assert original_board != new_board