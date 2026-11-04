"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before any other checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win condition
    moves = [(7, 6), (6, 6), (7, 7), (6, 7), (7, 8), (6, 8), (7, 9), (6, 9)]
    for row, col in moves:
        game.move(row, col)
    
    # Now game is in progress, make one more move to win
    game.move(7, 10)  # This should result in X winning
    
    # After game ends, attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Out-of-bounds move on finished game should also raise GameOverError
    with pytest.raises(GameOverError):
        game.move(20, 20)
    
    # Occupied cell move on finished game should also raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves that lead to a horizontal win on the 9th move
    moves = [
        (7, 6),  # X
        (6, 6),  # O
        (7, 7),  # X
        (6, 7),  # O
        (7, 8),  # X
        (6, 8),  # O
        (7, 9),  # X
        (6, 9),  # O
        (7, 10)  # X - should win
    ]
    
    # Play first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Game should still be in progress after 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Play the 9th move which should result in a win
    game.move(7, 10)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change the game state
    moves = [(7, 6), (6, 6), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_invalid_moves_during_game() -> None:
    """Test InvalidMoveError on out-of-bounds and occupied moves during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move to occupied cell
    
    # Game should still be in progress after invalid moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1  # Only one valid move recorded