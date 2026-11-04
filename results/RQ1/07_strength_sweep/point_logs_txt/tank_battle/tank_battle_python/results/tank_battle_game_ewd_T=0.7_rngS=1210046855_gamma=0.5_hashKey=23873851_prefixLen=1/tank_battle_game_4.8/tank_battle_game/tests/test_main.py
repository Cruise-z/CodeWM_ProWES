"""Protocol-level test for the tank battle game.

This test ensures basic runtime wiring and one small core rule
are working correctly according to the project protocol.
"""

import sys
from unittest.mock import patch, MagicMock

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
    custom_tank = Tank(x=10.0, y=20.0)
    custom_projectile = Projectile(x=5.0, y=15.0, velocity_x=1.0, velocity_y=2.0)
    custom_collision = Collision()
    custom_state = State()
    
    game = Game(
        tank=custom_tank,
        projectile=custom_projectile,
        collision=custom_collision,
        state=custom_state
    )
    
    assert game._tank is custom_tank
    assert game._projectile is custom_projectile
    assert game._collision is custom_collision
    assert game._state is custom_state


def test_game_run_method_calls_expected_functions():
    """Test that Game.run() calls all expected methods in correct order."""
    # Create a mock game instance
    game = Game()
    
    # Mock all the component methods to track calls
    with patch.object(game._tank, 'move') as mock_tank_move, \
         patch.object(game._tank, 'fire') as mock_tank_fire, \
         patch.object(game._projectile, 'move') as mock_projectile_move, \
         patch.object(game._projectile, 'interact') as mock_projectile_interact, \
         patch.object(game._collision, 'detect') as mock_collision_detect, \
         patch.object(game._state, 'update') as mock_state_update:
        
        # Call the run method
        game.run()
        
        # Verify all expected methods were called
        mock_tank_move.assert_called_once()
        mock_tank_fire.assert_called_once()
        mock_projectile_move.assert_called_once()
        mock_projectile_interact.assert_called_once()
        mock_collision_detect.assert_called_once()
        mock_state_update.assert_called_once()


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test collision when tank and projectile are close
    tank_close = Tank(x=0.0, y=0.0)
    projectile_close = Projectile(x=0.5, y=0.5)
    
    result = collision.detect(tank=tank_close, projectile=projectile_close)
    assert result is True
    
    # Test no collision when tank and projectile are far apart
    tank_far = Tank(x=0.0, y=0.0)
    projectile_far = Projectile(x=2.0, y=2.0)
    
    result = collision.detect(tank=tank_far, projectile=projectile_far)
    assert result is False
    
    # Test collision detection with None arguments
    result = collision.detect(tank=None, projectile=projectile_close)
    assert result is False
    
    result = collision.detect(tank=tank_close, projectile=None)
    assert result is False


def test_state_management():
    """Test state management functionality."""
    state = State()
    
    # Check initial state
    assert state.score == 0
    assert state.game_over is False
    
    # Test setting score
    state.set_score(100)
    assert state.score == 100
    
    # Test setting game over
    state.set_game_over(True)
    assert state.game_over is True


def test_main_function_runtime_wiring():
    """Test that the main function properly wires up and runs the game."""
    with patch('tank_battle_game.game.Game') as mock_game_class:
        # Setup mock to return a mock game instance
        mock_game_instance = MagicMock()
        mock_game_class.return_value = mock_game_instance
        
        # Import main function after mocking
        from Main import main
        
        # Call main function
        result = main()
        
        # Verify the game was instantiated and run
        mock_game_class.assert_called_once()
        mock_game_instance.run.assert_called_once()
        
        # Verify return value indicates success
        assert result == "Game executed successfully"


def test_main_function_error_handling():
    """Test that main function handles exceptions correctly."""
    with patch('tank_battle_game.game.Game') as mock_game_class:
        # Setup mock to raise an exception
        mock_game_class.side_effect = Exception("Test exception")
        
        # Import main function after mocking
        from Main import main
        
        # Call main function
        result = main()
        
        # Verify return value indicates failure
        assert result.startswith("Game failed with error:")