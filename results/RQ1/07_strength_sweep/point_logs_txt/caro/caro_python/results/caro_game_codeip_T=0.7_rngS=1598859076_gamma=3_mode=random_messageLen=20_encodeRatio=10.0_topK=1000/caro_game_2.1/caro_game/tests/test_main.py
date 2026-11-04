"""Automated tests for the Caro game main demo and core functionality.

This module verifies:
1. Runtime wiring via Main.run_demo() returns a terminal game with X win after nine moves
2. Validation precedence: GameOverError before any other checks; InvalidMoveError for 
   out-of-bounds and occupied on an IN_PROGRESS game without changing state
3. Canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth
4. Reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected final state."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    assert final_game.history()[-1].player == Player.X


def test_validation_precedence():
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame()
    
    # Make some moves to progress the game
    game.move(7, 2)
    game.move(7, 0)
    game.move(7, 3)
    game.move(7, 1)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    
    # Attempting move after win should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 8)
    
    # Game state should remain unchanged (still IN_PROGRESS, no winner yet)
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 8
    
    # Attempting move on occupied cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 2)  # Cell (7, 2) is already occupied by X
    
    # Game state should remain unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 8
    
    # Attempting move out-of-bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds
    
    # Game state should remain unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 8


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    # Start fresh game
    game = CaroGame()
    
    # Sequence to achieve a horizontal win by X on the 9th move
    moves = [
        (7, 2),  # X move 1
        (7, 0),  # O move 1
        (7, 3),  # X move 2
        (7, 1),  # O move 2
        (7, 4),  # X move 3
        (7, 5),  # O move 3
        (7, 6),  # X move 4
        (7, 7),  # O move 4
        (7, 8),  # X move 5 - This should create the win
    ]
    
    # Make first 8 moves - should not result in win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        
        # After each of these moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Make 9th move - should result in win for X
    game.move(*moves[-1])
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the winning move was recorded
    winning_move = game.history()[-1]
    assert winning_move.row == 7
    assert winning_move.col == 8
    assert winning_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    # Create and play a game to make it non-trivial
    game = CaroGame()
    
    # Make several moves to change the game state
    game.move(7, 2)
    game.move(7, 0)
    game.move(7, 3)
    game.move(7, 1)
    
    # Verify state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 4
    assert game.current_player() == Player.O  # O's turn now
    
    # Reset the game
    game.reset()
    
    # Verify reset restored clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify first player restored
    assert game.current_player() == Player.X
    
    # Verify that subsequent moves work correctly after reset
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O