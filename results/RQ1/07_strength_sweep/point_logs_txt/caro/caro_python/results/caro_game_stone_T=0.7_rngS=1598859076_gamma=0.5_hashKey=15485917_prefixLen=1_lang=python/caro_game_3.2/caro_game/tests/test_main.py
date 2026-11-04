"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This ends with X winning
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame()
    
    # Out-of-bounds moves should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells in IN_PROGRESS game."""
    game = CaroGame()
    
    # Make a valid move first
    game.move(7, 7)
    
    # Attempting to move to the same cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Sequence that leads to horizontal win for X on ninth move
    moves = [
        (7, 3),  # Move 1: Player X
        (7, 4),  # Move 2: Player O
        (7, 2),  # Move 3: Player X
        (7, 5),  # Move 4: Player O
        (7, 1),  # Move 5: Player X
        (7, 6),  # Move 6: Player O
        (7, 0),  # Move 7: Player X
        (7, 7),  # Move 8: Player O
        (7, 8),  # Move 9: Player X - wins!
    ]
    
    # Play first 8 moves, ensure no win
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play ninth move, should result in win
    game.move(*moves[8])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check history contains all 9 moves
    history = game.history()
    assert len(history) == 9
    for i, move in enumerate(history):
        expected_player = Player.X if i % 2 == 0 else Player.O
        assert move.player == expected_player
        assert move.row == moves[i][0]
        assert move.col == moves[i][1]


def test_reset_behavior() -> None:
    """Test that reset restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform some moves
    game.move(7, 3)
    game.move(7, 4)
    
    # Reset the game
    game.reset()
    
    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check history is cleared
    assert len(game.history()) == 0
    
    # Check game state is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Check we can still play
    game.move(7, 7)
    assert game.current_player() == Player.O