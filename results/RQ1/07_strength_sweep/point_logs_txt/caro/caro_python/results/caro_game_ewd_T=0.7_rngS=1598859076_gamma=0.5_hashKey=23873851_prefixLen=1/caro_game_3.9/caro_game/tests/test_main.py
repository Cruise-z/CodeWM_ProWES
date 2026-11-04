"""Automated tests verifying the Caro game implementation and runtime demo."""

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
    
    # Verify the move history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was at (7, 8) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that validation precedence is strictly followed."""
    game = CaroGame(first_player=Player.X)
    
    # First, make a valid move
    game.move(7, 3)
    
    # Try to move again when game is already over (should fail)
    with pytest.raises(GameOverError):
        game.move(7, 4)
    
    # Try to move out-of-bounds (should fail even if game isn't over yet)
    game2 = CaroGame(first_player=Player.X)
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
    
    # Try to move to occupied cell (should fail even if game isn't over yet)
    game3 = CaroGame(first_player=Player.X)
    game3.move(7, 3)
    with pytest.raises(InvalidMoveError):
        game3.move(7, 3)


def test_canonical_nine_move_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves that leads to a win on the 9th move
    moves = [
        (7, 3),  # X first
        (7, 4),  # O
        (7, 2),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 0),  # X
        (7, 7),  # O
        (7, 8),  # X - wins
    ]
    
    # All moves except the last one should be valid
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # Check status stays IN_PROGRESS until the last move
        if i < 7:
            assert game.status() == Status.IN_PROGRESS
    
    # The last move should result in X winning
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain all the moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Perform some moves
    game.move(7, 3)
    game.move(7, 4)
    
    # Verify the game state is not initial
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify the game state is restored to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    

def test_game_over_error_raised_after_win() -> None:
    """Test that GameOverError is raised after a win, even with valid moves."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves that leads to a win on the 9th move
    moves = [
        (7, 3),  # X first
        (7, 4),  # O
        (7, 2),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 0),  # X
        (7, 7),  # O
        (7, 8),  # X - wins
    ]
    
    # Execute moves
    for row, col in moves:
        game.move(row, col)
    
    # After the win, try another move (should fail)
    with pytest.raises(GameOverError):
        game.move(7, 9)


def test_game_over_error_raised_after_draw() -> None:
    """Test that GameOverError is raised after a draw, even with valid moves."""
    # This is a simplified case where the entire board becomes full (15x15 = 225 cells)
    # We'll create a game that fills the board to trigger a draw
    
    # We'll need a smaller board to easily test a draw scenario
    game = CaroGame(size=3, first_player=Player.X)
    
    # Fill board in a pattern that causes no win but a full board (simple strategy)
    # Let's arrange moves to fill all spaces without win
    draw_moves = [(0, 0), (1, 0), (2, 0), (0, 1), (1, 1), (2, 1), (0, 2), (1, 2), (2, 2)]
    
    # This should result in a draw since we fill all cells without a win
    for row, col in draw_moves:
        game.move(row, col)
    
    assert game.status() == Status.DRAW
    
    # Trying to move again should fail now with GameOverError
    with pytest.raises(GameOverError):
        game.move(2, 0)  # This is an arbitrary move, should fail


def test_invalid_move_error_for_out_of_bounds() -> None:
    """Test that InvalidMoveError is thrown for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move at negative indices (out of bounds)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to move beyond board edge
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to move at large index (for 15x15 board)
    with pytest.raises(InvalidMoveError):
        game.move(20, 20)
    
    # Try to move at negative column index (out of bounds)
    with pytest.raises(InvalidMoveError):
        game.move(5, -1)
    
    # Try to move at large column index (out of bounds)
    with pytest.raises(InvalidMoveError):
        game.move(5, 20)
    
    # Try to move at edge index (valid for 15x15, should work)
    game.move(0, 0)  # This should be valid
    assert game.status() == Status.IN_PROGRESS


def test_invalid_move_error_for_occupied_cell() -> None:
    """Test that InvalidMoveError is thrown for occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move to occupied cell (same location)
    game.move(5, 5)  # This is valid
    assert game.status() == Status.IN_PROGRESS
    
    # Try to move again to same cell (invalid)
    with pytest.raises(InvalidMoveError):
        game.move(5, 5)  # This should fail


def test_imports_work_correctly() -> None:
    """Test that imports work as expected without errors."""
    # Import Main directly to ensure it works as expected
    import Main
    
    # Import core caro modules
    import caro
    import caro.errors
    import caro.types
    import caro.board
    import caro.move
    import caro.rules
    import caro.game
    
    assert hasattr(caro, 'CaroGame')
    assert hasattr(caro, 'Player')
    assert hasattr(caro, 'Status')
    assert hasattr(caro, 'Move')
    assert hasattr(caro, 'InvalidMoveError')
    assert hasattr(caro, 'GameOverError')


def test_multiple_runs_are_deterministic() -> None:
    """Test that running the demo multiple times gives the same results."""
    result1 = run_demo()
    result2 = run_demo()
    result3 = run_demo()
    
    assert result1.status() == result2.status() == result3.status()
    assert result1.winner() == result2.winner() == result3.winner()
    assert len(result1.history()) == len(result2.history()) == len(result3.history())


def test_all_moves_in_history_are_correct() -> None:
    """Test all the recorded moves in history are correct."""
    expected_history = [
        (7, 3),  # X first
        (7, 4),  # O
        (7, 2),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 0),  # X
        (7, 7),  # O
        (7, 8),  # X - wins
    ]
    
    final_game = run_demo()
    history_moves = [(move.row, move.col) for move in final_game.history()]
    
    assert history_moves == expected_history
    
    # Also check player order
    expected_players = [Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X, Player.O, Player.X]
    history_players = [move.player for move in final_game.history()]
    
    assert history_players == expected_players