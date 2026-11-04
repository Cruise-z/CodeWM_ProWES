"""Automated tests verifying the Caro game implementation and runtime behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    final_game = run_demo()
    
    # Verify the final state is a win for X
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X (the winner)
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 7


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Play until game ends
    moves = [(7, 3), (8, 3), (7, 4), (8, 4), (7, 5), (8, 5), (7, 6), (8, 6), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError before any other checks
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Try to play on occupied cell - should raise InvalidMoveError even when game is over
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play first 8 moves, should not result in a win
    moves = [(7, 3), (8, 3), (7, 4), (8, 4), (7, 5), (8, 5), (7, 6), (8, 6)]
    for row, col in moves:
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Play the 9th move that results in a win
    game.move(7, 7)  # This should result in X winning
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the history contains all the correct moves
    history = game.history()
    assert len(history) == 9
    assert history[-1].row == 7
    assert history[-1].col == 7
    assert history[-1].player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.O)  # Start with O
    
    # Play some moves to change the state
    moves = [(7, 3), (8, 3), (7, 4), (8, 4), (7, 5), (8, 5), (7, 6), (8, 6), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify we have a winner
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Reset the game
    game.reset()
    
    # Verify the game state is restored to initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O  # Should be first player
    assert len(game.history()) == 0
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_invalid_move_errors() -> None:
    """Test various invalid move scenarios that raise InvalidMoveError."""
    game = CaroGame()
    
    # Try to move out of bounds (negative coordinate)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to move out of bounds (too large coordinate)
    with pytest.raises(InvalidMoveError):
        game.move(20, 0)
    
    # Try to move to occupied cell
    game.move(7, 3)  # Place first stone
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)  # Try to place on occupied cell
    
    # Try to move to occupied cell with different coordinates
    game.move(8, 3)  # Place second stone
    with pytest.raises(InvalidMoveError):
        game.move(8, 3)  # Try to place on occupied cell