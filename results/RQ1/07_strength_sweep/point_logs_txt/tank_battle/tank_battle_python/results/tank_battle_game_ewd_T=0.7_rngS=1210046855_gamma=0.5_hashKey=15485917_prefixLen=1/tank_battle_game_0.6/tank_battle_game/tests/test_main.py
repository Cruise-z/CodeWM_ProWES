"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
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
    Test that the basic runtime wiring works correctly.
    
    This test ensures that all the core modules can be imported and instantiated
    without issues, verifying the basic runtime setup.
    """
    # Test that all classes can be imported and instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that instances were created successfully
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection functionality.
    
    This test verifies that the collision detection logic works as expected
    with basic inputs.
    """
    # Create a collision detector instance
    collision = Collision()
    
    # Test collision detection with known positions
    tank_position = (0.0, 0.0)
    projectile_positions = [(0.0, 0.0), (1.5, 0.0), (0.5, 0.5)]
    
    # Expected results: first projectile collides, others don't
    expected_collisions = [True, False, False]
    
    # Perform collision detection
    actual_collisions = collision.detect(tank_position, projectile_positions)
    
    # Verify results match expectations
    assert actual_collisions == expected_collisions


def test_game_run_method():
    """
    Test that the game's run method executes without errors.
    
    This test ensures that the main game loop can execute without throwing
    exceptions, verifying basic functionality.
    """
    # Create a game instance
    game = Game()
    
    # Mock the component methods to avoid actual movement/firing logic
    with patch.object(game._tank, 'move'), \
         patch.object(game._tank, 'fire'), \
         patch.object(game._projectile, 'move'), \
         patch.object(game._projectile, 'interact'), \
         patch.object(game._collision, 'detect'), \
         patch.object(game._state, 'update'):
        
        # Call the run method - should not raise any exceptions
        result = game.run()
        
        # Verify the method returns the expected string
        assert result == "Game is running"