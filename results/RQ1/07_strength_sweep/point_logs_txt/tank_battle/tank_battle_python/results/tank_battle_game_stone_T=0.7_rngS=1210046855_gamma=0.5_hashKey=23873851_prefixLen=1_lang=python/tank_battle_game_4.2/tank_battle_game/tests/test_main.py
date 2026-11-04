"""Protocol-level test for the tank battle game.

This test ensures basic runtime wiring and one small core rule work correctly.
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
    custom_tank = Tank(position=(10.0, 20.0))
    custom_projectile = Projectile(position=(30.0, 40.0))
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


def test_game_run_method():
    """Test that Game.run() executes without errors."""
    game = Game()
    
    # Mock the component methods to avoid actual printing
    with patch.object(game._tank, 'move') as mock_tank_move:
        with patch.object(game._tank, 'fire') as mock_tank_fire:
            with patch.object(game._projectile, 'move') as mock_proj_move:
                with patch.object(game._projectile, 'interact') as mock_proj_interact:
                    with patch.object(game._collision, 'detect') as mock_collision_detect:
                        with patch.object(game._state, 'update') as mock_state_update:
                            
                            # Call the run method
                            game.run()
                            
                            # Verify all expected calls were made
                            mock_tank_move.assert_called_once()
                            mock_tank_fire.assert_called_once()
                            mock_proj_move.assert_called_once()
                            mock_proj_interact.assert_called_once()
                            mock_collision_detect.assert_called_once()
                            mock_state_update.assert_called_once()


def test_collision_detection():
    """Test the basic collision detection logic."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    collision = Collision()
    result = collision.detect(tank, projectile)
    
    # With collision radius of 1.0, distance sqrt(0.5^2 + 0.5^2) = sqrt(0.5) ≈ 0.707 < 1.0
    assert result is True


def test_collision_detection_no_collision():
    """Test that collision detection returns False when objects are too far apart."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(2.0, 2.0))
    
    collision = Collision()
    result = collision.detect(tank, projectile)
    
    # Distance sqrt(2^2 + 2^2) = sqrt(8) ≈ 2.828 > 1.0
    assert result is False


def test_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Check initial state
    data = state.get_data()
    assert data["score"] == 0
    assert data["health"] == 100
    assert data["game_over"] is False
    assert data["round_number"] == 1
    
    # Modify state
    state.set_data("score", 100)
    state.set_data("health", 50)
    
    # Check updated state
    data = state.get_data()
    assert data["score"] == 100
    assert data["health"] == 50


def test_main_function():
    """Test that the main function runs without errors."""
    # We're testing that main() can be called and returns proper exit code
    # This avoids actually running the full game loop which may have side effects
    
    with patch('sys.exit') as mock_exit:
        # Import main function inside the test to avoid circular imports
        from Main import main
        
        # Call main function
        exit_code = main()
        
        # Verify it exits successfully
        assert exit_code == 0
        mock_exit.assert_called_once_with(0)