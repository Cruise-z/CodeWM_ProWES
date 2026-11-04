"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    assert board_state[7][3] == Player.X
    assert board_state[7][11] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves until game ends
    moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10), (7, 11)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even though the board is full, we still raise GameOverError first
    assert game.status() == Status.X_WON


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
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
    
    # Ensure game state is unchanged after invalid moves
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play moves 1 through 8 (horizontal by X)
    moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10)]
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify no win after move 1-7
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # Verify the move was recorded correctly
        assert len(game.history()) == i + 1
        assert game.history()[i].row == row
        assert game.history()[i].col == col
        assert game.history()[i].player == Player.X
    
    # Play winning move 9 (by X)
    game.move(7, 11)
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the winning move was recorded correctly
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 11
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play some moves to make the game non-trivial
    moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify non-initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 5
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None