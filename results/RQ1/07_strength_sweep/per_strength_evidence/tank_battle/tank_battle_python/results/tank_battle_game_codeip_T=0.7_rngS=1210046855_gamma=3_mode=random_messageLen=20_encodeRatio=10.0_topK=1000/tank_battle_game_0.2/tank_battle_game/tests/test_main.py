"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
from unittest.mock import patch

# Import the modules that should be included in the test
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game can be instantiated and run without errors.
    
    This test ensures that all the core components can be imported
    and instantiated correctly, verifying the basic runtime wiring.
    """
    # Test that all classes can be imported and instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that the game has the expected components
    assert hasattr(game, 'tank')
    assert hasattr(game, 'projectile')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'state')
    
    # Verify that the components are of the correct types
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_core_rule_functionality():
    """
    Test one small core rule functionality.
    
    This test verifies that the core rule of collision detection
    works as expected by checking that the collision detection
    method returns the expected default value.
    """
    # Create a collision instance
    collision = Collision()
    
    # Call the detect method and verify it returns False (no collision by default)
    result = collision.detect()
    assert result is False


def test_game_run_method():
    """
    Test that the game run method executes without throwing exceptions.
    
    This test ensures that the main game loop can execute
    without any runtime errors.
    """
    # Create a game instance
    game = Game()
    
    # Mock the methods that would normally perform actions
    # to avoid actual side effects during testing
    with patch.object(game.tank, 'move') as mock_tank_move:
        with patch.object(game.tank, 'fire') as mock_tank_fire:
            with patch.object(game.projectile, 'move') as mock_projectile_move:
                with patch.object(game.projectile, 'interact') as mock_projectile_interact:
                    with patch.object(game.collision, 'detect') as mock_collision_detect:
                        with patch.object(game.state, 'update') as mock_state_update:
                            
                            # Call the run method
                            game.run()
                            
                            # Verify that all expected methods were called
                            mock_tank_move.assert_called_once()
                            mock_tank_fire.assert_called_once()
                            mock_projectile_move.assert_called_once()
                            mock_projectile_interact.assert_called_once()
                            mock_collision_detect.assert_called_once()
                            mock_state_update.assert_called_once()


def test_main_function():
    """
    Test that the main function can be called without errors.
    
    This test verifies that the main entry point of the application
    can be executed successfully.
    """
    # Import the main function
    from Main import main
    
    # Call the main function and verify it returns the expected string
    result = main()
    assert result == "Game started successfully"