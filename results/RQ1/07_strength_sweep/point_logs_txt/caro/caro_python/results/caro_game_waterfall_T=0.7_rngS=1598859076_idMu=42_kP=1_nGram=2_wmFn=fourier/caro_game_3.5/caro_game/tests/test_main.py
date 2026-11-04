"""Automated tests for the Caro game main runtime and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() executes the canonical sequence correctly."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly nine moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was indeed at (7, 13) by X
    last_move = final_game.history()[-1]
    assert isinstance(last_move, Move)
    assert last_move.row == 7
    assert last_move.col == 13
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to get to a win state
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 9)  # X
    game.move(7, 10)  # O
    game.move(7, 11)  # X
    game.move(7, 12)  # O
    game.move(7, 13)  # X - should win
    
    # Verify game is now won
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 14)
    
    # Even if the position is out of bounds, GameOverError takes precedence
    with pytest.raises(GameOverError):
        game.move(-1, 0)
    
    # Even if the position is occupied, GameOverError takes precedence
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_canonical_nine_move_horizontal_win() -> None:
    """Verify canonical nine-move sequence results in X win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Make first eight moves without a win
    moves_before_ninth = (
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10),  # O
        (7, 11),  # X
        (7, 12),  # O
    )
    
    for row, col in moves_before_ninth:
        game.move(row, col)
        # Verify game continues in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make ninth move that should cause X win
    game.move(7, 13)  # X - should win
    
    # Verify win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify board reflects the win
    board_state = game.board()
    assert board_state[7][13] == Player.X  # Winning move is placed
    assert board_state[7][12] == Player.O  # Previous move is still there


def test_reset_behavior() -> None:
    """Verify reset() properly resets game to initial conditions."""
    # Run canonical demo to get a game with a winner
    original_game = run_demo()
    
    # Reset it
    original_game.reset()
    
    # Check board is empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check history is cleared
    assert len(original_game.history()) == 0
    
    # Check status is IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Check winner is None
    assert original_game.winner() is None
    
    # Check current player is first player
    assert original_game.current_player() == Player.X
    
    # Check that we can make a move after reset
    original_game.move(7, 7)
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 1


def test_invalid_move_errors() -> None:
    """Verify InvalidMoveError is properly raised for various violations."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move on an IN_PROGRESS game
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Assuming 15x15 board
    
    # Test occupied cell on an IN_PROGRESS game
    game.move(7, 7)  # First valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Same cell again