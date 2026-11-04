"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by X
    assert game.history()[-1].player == Player.X
    
    # Verify board reflects the final state
    board_state = game.board()
    assert board_state[7][11] == Player.X  # Last winning move


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WON
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Create a new game to test invalid moves during IN_PROGRESS
    new_game = CaroGame()
    
    # Out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        new_game.move(15, 0)  # Assuming 15x15 board
    
    # Move on occupied cell should raise InvalidMoveError
    new_game.move(0, 0)
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create a new game
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    moves = [
        (7, 3),  # X
        (7, 4),  # O  
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins here
    ]
    
    # Play first 8 moves, check no win yet
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the 9th move, should result in win
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history has all 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    # Create a game and play some moves
    game = CaroGame()
    
    # Play a few moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify clean state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Default first player
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None