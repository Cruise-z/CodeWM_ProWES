"""Automated tests for the Caro game implementation and runtime demo."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    final_game = run_demo()
    
    # Verify the final state is a win for X
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was at (6, 5) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 6
    assert last_move.col == 5
    assert last_move.player == Player.X
    
    # Verify board reflects the final state
    board = final_game.board()
    assert board[6][1] == Player.X
    assert board[6][2] == Player.X
    assert board[6][3] == Player.X
    assert board[6][4] == Player.X
    assert board[6][5] == Player.X
    assert board[7][1] == Player.O
    assert board[7][2] == Player.O
    assert board[7][3] == Player.O
    assert board[7][4] == Player.O


def test_validation_precedence() -> None:
    """Test that validation precedence is correct: GameOverError before others."""
    game = CaroGame(first_player=Player.X)
    
    # Play until we reach a win state
    moves = [
        (6, 1),  # X
        (7, 1),  # O
        (6, 2),  # X
        (7, 2),  # O
        (6, 3),  # X
        (7, 3),  # O
        (6, 4),  # X
        (7, 4),  # O
        (6, 5),  # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now in a won state
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Try to play on occupied cell - should raise InvalidMoveError  
    # But this is before GameOverError check, so GameOverError should be raised
    # Even though the cell (6, 1) is already occupied, since game is over,
    # we check GameOverError first
    with pytest.raises(GameOverError):
        game.move(6, 1)

    # Try to play out-of-bounds - should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(-1, 0)
    
    # Verify the game state didn't change due to failed moves
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_canonical_nine_move_win() -> None:
    """Test canonical nine-move horizontal X win exactly as designed."""
    game = CaroGame(first_player=Player.X)
    
    # The exact sequence from the original Main.py
    moves = [
        (6, 1),  # X
        (7, 1),  # O
        (6, 2),  # X
        (7, 2),  # O
        (6, 3),  # X
        (7, 3),  # O
        (6, 4),  # X
        (7, 4),  # O
        (6, 5),  # X - wins
    ]
    
    # Play moves one by one and verify game state
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Verify after first 8 moves, game is still in progress
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        # After 9th move, X wins
        else:
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Verify the final history matches expectations
    history = game.history()
    assert len(history) == 9
    assert history[8].row == 6
    assert history[8].col == 5
    assert history[8].player == Player.X
    
    # Verify board shows the win
    board = game.board()
    for col in range(1, 6):
        assert board[6][col] == Player.X
    assert board[7][1] == Player.O
    assert board[7][2] == Player.O
    assert board[7][3] == Player.O
    assert board[7][4] == Player.O


def test_reset_behavior() -> None:
    """Test that reset restores the game to pristine initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [
        (6, 1),  # X
        (7, 1),  # O
        (6, 2),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Because X played, then O
    assert len(game.history()) == 3
    
    # Perform reset
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Back to first player
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None


def test_error_conditions() -> None:
    """Test various invalid move scenarios that raise InvalidMoveError."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out of bounds (row)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to move out of bounds (column)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Try to move to occupied cell
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell
    
    # Try to move to occupied cell in different location
    game.move(1, 0)  # Second move is valid
    with pytest.raises(InvalidMoveError):
        game.move(1, 0)  # Try to occupy same cell
    
    # Verify no state change due to InvalidMoveError
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Since X started and made one valid move