"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the board has the expected configuration
    board_state = game.board()
    assert board_state[7][7] == Player.X  # Center move
    assert board_state[7][6] == Player.O  # Second move
    assert board_state[7][8] == Player.X  # Third move
    assert board_state[7][5] == Player.O  # Fourth move
    assert board_state[7][9] == Player.X  # Fifth move
    assert board_state[7][4] == Player.O  # Sixth move
    assert board_state[7][10] == Player.X  # Seventh move
    assert board_state[7][3] == Player.O  # Eighth move
    assert board_state[7][11] == Player.X  # Ninth move (winning move)


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before any other checks."""
    game = run_demo()  # This ends with X_WON
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Reset the game to IN_PROGRESS state
    game.reset()
    
    # Move that is out-of-bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column
    
    # Move that occupies an existing cell should raise InvalidMoveError
    game.move(0, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Reset the game state to start fresh
    game = CaroGame(first_player=Player.X)
    
    # List of moves corresponding to the canonical horizontal win sequence
    moves = [
        (7, 7),  # Move 1: Center of board
        (7, 6),  # Move 2: Left of center
        (7, 8),  # Move 3: Right of center
        (7, 5),  # Move 4: Further left
        (7, 9),  # Move 5: Further right
        (7, 4),  # Move 6: Even further left
        (7, 10), # Move 7: Even further right
        (7, 3),  # Move 8: Extending leftward
        (7, 11), # Move 9: Completing horizontal 5-in-a-row for X
    ]
    
    # Play moves 1-8: should not result in a win
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Move 9: should result in X winning
    game.move(moves[8][0], moves[8][1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    # Run the canonical demo
    game = run_demo()
    
    # Reset the game
    game.reset()
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify winner is None
    assert game.winner() is None
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify current player is reset to first player
    assert game.current_player() == Player.X
    
    # Verify the initial state matches fresh instantiation
    fresh_game = CaroGame(first_player=Player.X)
    assert game.board() == fresh_game.board()
    assert game.status() == fresh_game.status()
    assert game.current_player() == fresh_game.current_player()


def test_game_over_error_raised_after_win() -> None:
    """Test that GameOverError is correctly raised after a win."""
    game = CaroGame(first_player=Player.X)
    
    # Proceed with moves until a win occurs (horizontal win on 9th move)
    moves = [
        (7, 7), (7, 6), (7, 8), (7, 5), (7, 9),
        (7, 4), (7, 10), (7, 3), (7, 11)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # At this point, game should be won by X
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)