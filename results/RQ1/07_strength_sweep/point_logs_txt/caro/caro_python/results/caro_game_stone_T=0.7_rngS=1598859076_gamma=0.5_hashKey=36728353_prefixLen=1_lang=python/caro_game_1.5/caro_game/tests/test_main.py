"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board shows the final configuration
    board = final_game.board()
    assert board[7][6] == Player.X
    assert board[7][7] == Player.X
    assert board[7][8] == Player.X
    assert board[7][9] == Player.X
    assert board[7][10] == Player.X


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a winning position for X
    moves = [(7, 6), (6, 6), (7, 7), (6, 7), (7, 8), (6, 8), (7, 9), (6, 9)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Make the winning move
    game.move(7, 10)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should remain unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError conditions: out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Game state should remain unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.board()[7][7] == Player.X


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play the first 8 moves without a win
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Game should remain in progress after each move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Make the ninth move to win
    game.move(7, 10)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change the game state
    moves = [(7, 6), (6, 6), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board = game.board()
    for row in range(len(board)):
        for col in range(len(board[row])):
            assert board[row][col] is None