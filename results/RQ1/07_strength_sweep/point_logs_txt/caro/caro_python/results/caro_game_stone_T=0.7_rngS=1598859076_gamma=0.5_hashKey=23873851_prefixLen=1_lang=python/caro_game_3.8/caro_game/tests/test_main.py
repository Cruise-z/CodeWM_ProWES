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
    # But this is before GameOverError check, which should be enforced
    # Since the game is over, this should be caught by GameOverError
    with pytest.raises(GameOverError):
        game.move(6, 1)
    
    # Try to play out-of-bounds - should be caught by GameOverError too
    with pytest.raises(GameOverError):
        game.move(-1, 0)


def test_canonical_nine_move_win() -> None:
    """Test canonical nine-move horizontal X win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves without win
    first_eight_moves = [
        (6, 1),  # X
        (7, 1),  # O
        (6, 2),  # X
        (7, 2),  # O
        (6, 3),  # X
        (7, 3),  # O
        (6, 4),  # X
        (7, 4),  # O
    ]
    
    for row, col in first_eight_moves:
        game.move(row, col)
    
    # Verify no win yet
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 8
    
    # Play the ninth move that causes X win
    game.move(6, 5)  # X - wins
    
    # Verify X wins immediately after this move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to pristine initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to establish non-empty board
    moves = [
        (6, 1),  # X
        (7, 1),  # O
        (6, 2),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the board has content and we have a history
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O  # because X started and moved
    
    # Reset game
    game.reset()
    
    # Verify clean state after reset
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # restored to first player
    assert game.board() == [[None] * 15 for _ in range(15)]  # empty board


def test_invalid_move_errors() -> None:
    """Test proper InvalidMoveError raises for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try moving out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col
    
    # Try placing on occupied cell (while still IN_PROGRESS)
    game.move(5, 5)  # X
    with pytest.raises(InvalidMoveError):
        game.move(5, 5)  # Try to place on already occupied cell
    
    # Verify state didn't change
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None


def test_game_over_error_not_raised_for_valid_moves_when_game_in_progress():
    """Test GameOverError is not raised for valid moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # All moves in this sequence should be valid
    valid_moves = [
        (6, 1),  # X
        (7, 1),  # O
        (6, 2),  # X
    ]
    
    for row, col in valid_moves:
        game.move(row, col)
    
    # Verify no game over events occurred
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None