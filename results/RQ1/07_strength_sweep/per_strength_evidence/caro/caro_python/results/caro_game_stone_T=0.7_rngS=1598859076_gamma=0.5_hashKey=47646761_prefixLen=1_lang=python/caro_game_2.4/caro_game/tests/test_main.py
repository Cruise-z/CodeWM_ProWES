"""Automated tests for the Caro game main module and core functionality."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns a terminal game."""
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the winner is Player.X
    assert game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the board is fully populated (since it's a win condition and 9 moves were played)
    board_state = game.board()
    empty_cells = sum(row.count(None) for row in board_state)
    assert empty_cells == 0


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Play until game ends in a win
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify the state remains unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Trying to make an invalid move (out-of-bounds) should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(20, 20)
    
    # Trying to make an invalid move (occupied cell) should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Play the first eight moves without a win
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
    ]
    
    # After the 8th move, game should still be in progress
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify the game is still IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # After 8 moves, there should be 8 moves in the history
        assert len(game.history()) == i + 1
    
    # On 9th move, X wins
    game.move(7, 10)  # X wins
    
    # Verify the win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the 9th move is recorded correctly
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 10
    assert last_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores the board to initial state."""
    game = CaroGame()
    
    # Make a few moves
    moves = [
        (7, 6),  # X
        (7, 5),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress and has history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.winner() is None
    assert game.current_player() == Player.O  # O's turn
    
    # Reset the game
    game.reset()
    
    # After reset, game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # X starts again
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None