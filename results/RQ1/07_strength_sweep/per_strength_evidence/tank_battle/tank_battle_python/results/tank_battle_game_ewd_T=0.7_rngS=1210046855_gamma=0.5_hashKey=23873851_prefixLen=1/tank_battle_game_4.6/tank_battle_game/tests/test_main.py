"""Protocol-level test for the tank battle game.

This test ensures basic runtime wiring and one small core rule
are working correctly according to the protocol specification.
"""

import sys
from unittest.mock import patch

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


def test_game_run_method_exists():
    """Test that Game has a run method."""
    game = Game()
    
    # Should not raise an exception
    game.run()


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test with no tank or projectile (should return False)
    result = collision.detect()
    assert result is False
    
    # Test with tank at origin and projectile at origin (should collide)
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=0.0, y=0.0)
    result = collision.detect(tank=tank, projectile=projectile)
    assert result is True
    
    # Test with tank at origin and projectile at distance (should not collide)
    projectile = Projectile(x=2.0, y=0.0)
    result = collision.detect(tank=tank, projectile=projectile)
    assert result is False


def test_state_management():
    """Test basic state management functionality."""
    state = State()
    
    # Check initial state
    assert state.get_score() == 0
    assert state.is_game_over() is False
    
    # Modify state
    state.set_score(100)
    state.set_game_over(True)
    
    # Verify changes
    assert state.get_score() == 100
    assert state.is_game_over() is True


def test_main_function_success_case():
    """Test main function when game runs successfully."""
    with patch('tank_battle_game.game.Game') as mock_game_class:
        # Setup mock to avoid actual game execution
        mock_game_instance = mock_game_class.return_value
        mock_game_instance.run.return_value = None
        
        # Import main after mocking to ensure mock is active
        from Main import main
        
        # Execute main function
        result = main()
        
        # Verify expected behavior
        assert result == "Game executed successfully"
        mock_game_class.assert_called_once()
        mock_game_instance.run.assert_called_once()


def test_main_function_failure_case():
    """Test main function when game fails."""
    with patch('tank_battle_game.game.Game') as mock_game_class:
        # Setup mock to raise an exception
        mock_game_class.side_effect = Exception("Test exception")
        
        # Import main after mocking to ensure mock is active
        from Main import main
        
        # Execute main function
        result = main()
        
        # Verify expected behavior
        assert result.startswith("Game failed with error:")
        mock_game_class.assert_called_once()