"""Protocol-level pytest tests for Caro game runtime wiring and core rules.

Verifies:
- Runtime wiring via Main.run_demo()
- Canonical nine-move horizontal win
- Validation precedence (GameOverError before other checks)
- InvalidMoveError on out-of-bounds/occupied during IN_PROGRESS
- Reset behavior restores clean initial state
"""

import sys
from typing import List

# Test imports
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that run_demo executes correctly and returns a terminal game with X win after nine moves."""
    # Capture output
    import io
    from contextlib import redirect_stdout
    
    f = io.StringIO()
    with redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()

    # Verify single output line matches expectation
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', got '{output}'"


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before other validation checks if game is already over."""
    game = CaroGame()
    
    # Win the game
    moves_to_win = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),  # First five X moves
    ]
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Now game is in progress, finish the win
    game.move(7, 4)  # Completes a horizontal win for X
    
    # Verify the status is X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting to make a move now should raise GameOverError
    try:
        game.move(7, 3)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected behavior
    
    
def test_validation_precedence_invalid_moves() -> None:
    """Test InvalidMoveError for various invalid scenarios while game is in progress."""    
    game = CaroGame()
    
    # Test move out of bounds
    try:
        game.move(-1, 0)
        assert False, "Should have raised InvalidMoveError for negative row"
    except InvalidMoveError:
        pass  # Expected behavior

    try:
        game.move(15, 0)
        assert False, "Should have raised InvalidMoveError for oversized row"
    except InvalidMoveError:
        pass  # Expected behavior

    try:
        game.move(7, -1)
        assert False, "Should have raised InvalidMoveError for negative column"
    except InvalidMoveError:
        pass  # Expected behavior

    try:
        game.move(7, 15)
        assert False, "Should have raised InvalidMoveError for oversized col"
    except InvalidMoveError:
        pass  # Expected behavior

    # Test move on already occupied space
    try:
        game.move(7, 6)
        game.move(7, 6)  # Second move to occupied space
        assert False, "Should have raised InvalidMoveError for occupied space"        
    except InvalidMoveError:
        pass  # Expected behavior

        
def test_canonical_nine_move_horizontal_win() -> None:
    """Test the precise nine move sequence to verify horizontal win on ninth move."""
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),  # First five X moves
        (7, 4), (7, 3), (7, 2), (7, 1)           # Next four O moves
    ]
    
    expected_status_after_ninth = Status.X_WON
    expected_history_length = 9

    game = CaroGame(first_player=Player.X)
    
    for i, (r, c) in enumerate(moves[:-1]):
        game.move(r, c)
    
    # Verify that no wins occurred yet
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == expected_history_length - 1
    
    last_move_row, last_move_col = moves[-1]
    try:
        game.move(last_move_row, last_move_col)
    except GameOverError:
        assert False, f"Limited move sequence should not raise error, it should win on ninth move. Index was {len(game.history())}"

    # Verify that the ninth move resulted in win
    assert game.status() == expected_status_after_ninth
    assert game.winner() == Player.X
    assert len(game.history()) == expected_history_length
        
    
def test_reset_behavior() -> None:
    """Test the CaroGame's reset method correctly restores clean initial state."""
    initial_size = 15
    initial_first_player = Player.O
    
    original_game = CaroGame(size=initial_size, first_player=initial_first_player)
    
    moves = [
        (7, 6), (7, 7), (7, 8),
        (7, 9), (7, 5), (7, 4)  # 6 plays to populate some board
    ]
    
    for row, col in moves:
        try:
            original_game.move(row, col)
        except GameOverError:
            break  # Might win early
    
    board_before_reset = [[cell for cell in row] for row in original_game.board()]
    history_before_reset = original_game.history()
    current_player_before_reset = original_game.current_player()
    winner_before_reset = original_game.winner()
    status_before_reset = original_game.status() 
                
    original_game.reset()

    board_after_reset = [[cell for cell in row] for row in original_game.board()]
    history_after_reset = original_game.history()
    current_player_after_reset = original_game.current_player()
    winner_after_reset = original_game.winner()
    status_after_reset = original_game.status() 
                        
    expected_empty_board = [[None for _ in range(initial_size)] for _ in range(initial_size)]
    
    expected_initial_current_player = Player.O
    
    expected_initial_status = Status.IN_PROGRESS
    expected_initial_winner = None
    
    expected_initial_empty_history: List = []

    # Verify the board is completely reset
    assert board_before_reset != board_after_reset, f'Original board and reset boards are identical. This means the board did not change during the sequence, or reset did not occur properly'
    assert (board_after_reset == expected_empty_board), f'After reset, board content does not equal all-NONE board. Found {repr(board_after_reset)}'
      
    # Verify that the rest is also correctly cleared/reset
    assert history_after_reset == expected_initial_empty_history, f'History after reset was not cleared. Found {repr(history_after_reset)}'
    assert current_player_after_reset == expected_initial_current_player, f'After reset, next move is not set correctly. Expected {Player.O} but got {repr(current_player_after_reset)}'
    assert status_after_reset == expected_initial_status, f'After reset, status is not properly set to INIT. Found {repr(status_after_reset)}'
    assert winner_after_reset == expected_initial_winner, f'After reset, winner is not None. Found {repr(winner_before_reset)}'