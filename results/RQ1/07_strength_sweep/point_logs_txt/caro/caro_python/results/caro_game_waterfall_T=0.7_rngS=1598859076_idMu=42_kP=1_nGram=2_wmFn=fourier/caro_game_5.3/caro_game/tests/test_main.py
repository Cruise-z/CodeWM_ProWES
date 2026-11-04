""" Automated tests for the Caro game main runtime and core behaviors."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_demo():
    """Verify runtime wiring and the canonical nine-move demo execution."""
    # Run the demo sequence from Main.py
    final_game = run_demo()
    
    # Verify game ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify all moves were by Player.X
    moves = final_game.history()
    assert all(move.player == Player.X for move in moves)
    
    # Verify move positions are correct (horizontal row 7)
    expected_positions = [(7, i) for i in range(9)]
    actual_positions = [(move.row, move.col) for move in moves]
    assert actual_positions == expected_positions
    

def test_validation_precedence():
    """Verify validation order: GameOverError before other validations."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to get to a win state
    moves = [(7, i) for i in range(9)]
    for row, col in moves[:-1]:  # All except last
        game.move(row, col)
    
    # Now game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if position is valid and free, GameOverError still raised
    with pytest.raises(GameOverError):
        game.move(0, 1)
        

def test_invalid_moves_during_progress():
    """Verify InvalidMoveError for out-of-bounds or occupied positions in IN_PROGRESS state."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move (negative)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (beyond size limit)
    with pytest.raises(InvalidMoveError):
        game.move(20, 0)
    
    # Test occupied position
    game.move(7, 0)  # First move is fine
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Same position, now occupied


def test_canonical_nine_move_horizontal_win():
    """Verify canonical nine-move sequence results in X winning on the ninth move."""
    game = CaroGame(first_player=Player.X)
    moves = [(7, i) for i in range(9)]

    # Make first eight moves (no win yet)
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Ensure game continues after each valid move  
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        if i < 7:
            # Check player alternated correctly
            assert game.current_player() == Player.O if i % 2 == 0 else Player.X
    
    # Make final (ninth) move that should cause X win
    final_row, final_col = moves[-1]
    game.move(final_row, final_col)
    
    # Verify game ended with X winning
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Check final player state (should not change since game ended)
    assert game.current_player() == Player.O  # Previous player


def test_reset_behavior():
    """Verify game reset restores clean state."""
    # Set up game with moves to establish non-initial state
    game = CaroGame(first_player=Player.X)
    moves = [(7, i) for i in range(5)]
    
    # Make several moves to get non-initial state
    for row, col in moves:
        game.move(row, col)

    # Reset game
    game.reset()
    
    # Check board reset
    board_state = game.board()
    expected_board = [[None] * 15 for _ in range(15)]
    assert board_state == expected_board
    
    # Check history cleared
    assert len(game.history()) == 0
    
    # Check status back to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check winner reset
    assert game.winner() is None

    # Check current player reverted to first player
    assert game.current_player() == Player.X
    
    # Check that game can now accept new moves
    game.move(7, 0)  # First available position
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1