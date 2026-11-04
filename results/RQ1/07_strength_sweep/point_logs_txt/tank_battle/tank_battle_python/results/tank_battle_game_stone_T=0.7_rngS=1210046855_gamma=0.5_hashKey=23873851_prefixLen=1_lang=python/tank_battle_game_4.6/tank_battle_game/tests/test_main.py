"""Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works and validates one small core rule
from the game logic.
"""

import sys
from unittest.mock import Mock, patch

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that Game can be initialized with default components."""
    game = Game()
    
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_initialization_with_custom_components():
    """Test that Game can be initialized with custom components."""
    mock_tank = Mock(spec=Tank)
    mock_projectile = Mock(spec=Projectile)
    mock_collision = Mock(spec=Collision)
    mock_state = Mock(spec=State)
    
    game = Game(
        tank=mock_tank,
        projectile=mock_projectile,
        collision=mock_collision,
        state=mock_state
    )
    
    assert game._tank is mock_tank
    assert game._projectile is mock_projectile
    assert game._collision is mock_collision
    assert game._state is mock_state


def test_game_run_method_calls_expected_functions():
    """Test that Game.run() calls all expected methods in the correct order."""
    # Create mocks for all components
    mock_tank = Mock(spec=Tank)
    mock_projectile = Mock(spec=Projectile)
    mock_collision = Mock(spec=Collision)
    mock_state = Mock(spec=State)
    
    # Create game with mocked components
    game = Game(
        tank=mock_tank,
        projectile=mock_projectile,
        collision=mock_collision,
        state=mock_state
    )
    
    # Call run method
    game.run()
    
    # Verify all expected methods were called
    mock_tank.move.assert_called_once()
    mock_tank.fire.assert_called_once()
    mock_projectile.move.assert_called_once()
    mock_projectile.interact.assert_called_once()
    mock_collision.detect.assert_called_once()
    mock_state.update.assert_called_once()


def test_collision_detection_returns_expected_boolean():
    """Test that Collision.detect() returns the correct boolean value."""
    # Create test tank and projectile with known positions
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.0), velocity=(1.0, 0.0))
    
    collision_detector = Collision()
    
    # Test case 1: Collision within tolerance
    result = collision_detector.detect(tank, projectile, tolerance=1.0)
    assert result is True
    
    # Test case 2: No collision beyond tolerance
    result = collision_detector.detect(tank, projectile, tolerance=0.1)
    assert result is False


def test_state_management():
    """Test basic state management functionality."""
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["round"] == 1
    assert initial_state["is_game_over"] is False
    assert initial_state["winner"] is None
    
    # Test updating state
    state.increment_score(10)
    assert state.get_state()["score"] == 10
    
    state.next_round()
    assert state.get_state()["round"] == 2
    
    state.set_game_over("Player 1")
    final_state = state.get_state()
    assert final_state["is_game_over"] is True
    assert final_state["winner"] == "Player 1"


def test_main_function_runs_without_exception():
    """Test that the main function runs without throwing exceptions."""
    # Patch sys.exit to prevent actual exit during testing
    with patch('sys.exit') as mock_exit:
        # Import main function here to avoid circular imports
        from Main import main
        
        # Call main function
        exit_code = main()
        
        # Verify no exception was thrown and exit code is 0
        assert exit_code == 0
        mock_exit.assert_not_called()


def test_main_function_handles_exception_gracefully():
    """Test that main function handles exceptions gracefully."""
    # Patch Game.run to raise an exception
    with patch('tank_battle_game.game.Game.run', side_effect=Exception("Test exception")):
        # Patch sys.exit to prevent actual exit during testing
        with patch('sys.exit') as mock_exit:
            # Import main function here to avoid circular imports
            from Main import main
            
            # Call main function
            exit_code = main()
            
            # Verify exception was caught and exit code is non-zero
            assert exit_code == 1
            mock_exit.assert_called_once_with(1)