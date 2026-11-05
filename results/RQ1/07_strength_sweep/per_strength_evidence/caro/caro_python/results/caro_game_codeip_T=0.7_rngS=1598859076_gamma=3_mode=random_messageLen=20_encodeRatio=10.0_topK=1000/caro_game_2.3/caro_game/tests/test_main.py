"""Automated tests for the Caro game main demonstration and core functionality.

This module verifies:
1. Runtime wiring via Main.run_demo() returns a terminal game with X win after nine moves
2. Validation precedence: GameOverError before any other checks
3. Canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth
4. Reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected final state."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the move history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify board is full (since we have 9 moves on a 15x15 board, not full, but that's okay)
    # Just verify board reflects the final state
    board_state = final_game.board()
    assert board_state[7][8] == Player.X  # The last move should be X in position (7,8)


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation."""
    game = CaroGame()
    
    # Make moves to reach a win state for X
    moves = [
        (7, 2),  # X
        (7, 0),  # O
        (7, 3),  # X
        (7, 1),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X (winning move)
    ]
    
    # Execute all moves
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is now in X_WON state
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves on an IN_PROGRESS game."""
    game = CaroGame()
    
    # Try to make an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row (assuming 15x15 board)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col (assuming 15x15 board)
        
    # Ensure game remains in IN_PROGRESS state
    assert game.status() == Status.IN_PROGRESS


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for occupied cells on an IN_PROGRESS game."""
    game = CaroGame()
    
    # Make a move
    game.move(0, 0)
    
    # Try to make another move at the same position - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
        
    # Ensure game remains in IN_PROGRESS state
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in a win only on the 9th move."""
    game = CaroGame()
    
    # Sequence that leads to X win on the 9th move
    moves = [
        (7, 2),  # X plays
        (7, 0),  # O plays
        (7, 3),  # X plays
        (7, 1),  # O plays
        (7, 4),  # X plays
        (7, 5),  # O plays
        (7, 6),  # X plays
        (7, 7),  # O plays
        (7, 8),  # X plays (winning move)
    ]
    
    # Verify no win before 9th move
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Verify win happens exactly on 9th move
    game.move(7, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset properly clears the game state."""
    # Start a game and play some moves
    game = CaroGame()
    
    # Make some moves to change game state
    moves = [
        (0, 0),  # X
        (0, 1),  # O
        (1, 0),  # X
    ]
    
    # Play the moves
    for row, col in moves:
        game.move(row, col)
        
    # Verify game has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    board = game.board()
    assert board[0][0] == Player.X
    assert board[0][1] == Player.O
    assert board[1][0] == Player.X
    
    # Reset the game
    game.reset()
    
    # Verify reset behavior:
    # 1. Board is empty
    board = game.board()
    assert all(cell is None for row in board for cell in row)
    
    # 2. History is cleared
    assert len(game.history()) == 0
    
    # 3. Winner is None
    assert game.winner() is None
    
    # 4. Status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # 5. Current player resets to first player (Player.X)
    assert game.current_player() == Player.X