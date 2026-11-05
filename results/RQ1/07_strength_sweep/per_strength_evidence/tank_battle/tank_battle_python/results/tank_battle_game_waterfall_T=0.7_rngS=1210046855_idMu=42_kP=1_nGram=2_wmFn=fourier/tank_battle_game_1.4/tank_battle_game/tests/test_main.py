"""
Protocol-level test for the tank battle game.

This test ensures basic runtime wiring and validates one small core rule
of the tank battle game as specified in the design.
"""

import sys
import os
from unittest.mock import patch

# Add the project root to the path to allow imports
sys.path.insert(0, os.path.abspath('.'))

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the main game components can be imported and instantiated.
    
    This test verifies the basic runtime wiring by ensuring all
    core modules can be imported and their classes can be instantiated.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test that all classes can be instantiated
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


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection between tank and projectile.
    
    This test verifies the collision detection logic works correctly
    with a simple scenario.
    """
    # Create a tank at position (0, 0) facing east (0 degrees)
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Create a projectile at position (15, 0) moving east (0 degrees)
    projectile = Projectile(x=15.0, y=0.0, direction=0.0)
    
    # Create collision detector
    collision = Collision()
    
    # Check if they collide (distance is 15, collision distance is 20)
    # They should collide since 15 < 20
    result = collision.detect_tank_projectile(tank, projectile)
    assert result is True
    
    # Move the projectile further away
    projectile.x = 25.0
    
    # Now they should not collide
    result = collision.detect_tank_projectile(tank, projectile)
    assert result is False
    
    # Test with different positions
    tank.x = 10.0
    tank.y = 10.0
    projectile.x = 15.0
    projectile.y = 15.0
    
    # Distance should be sqrt(50) ≈ 7.07 < 20, so they should collide
    result = collision.detect_tank_projectile(tank, projectile)
    assert result is True


def test_core_rule_projectile_movement():
    """
    Test one small core rule: projectile movement logic.
    
    This test verifies that projectiles move correctly based on their
    direction and speed.
    """
    # Create a projectile moving north-east (45 degrees)
    projectile = Projectile(x=0.0, y=0.0, direction=45.0, speed=10.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Calculate expected movement
    import math
    angle_rad = math.radians(45.0)
    expected_dx = math.cos(angle_rad) * 10.0
    expected_dy = math.sin(angle_rad) * 10.0
    
    # Check that the position changed correctly
    assert abs(projectile.x - (initial_x + expected_dx)) < 0.001
    assert abs(projectile.y - (initial_y + expected_dy)) < 0.001


def test_core_rule_tank_movement():
    """
    Test one small core rule: tank movement logic.
    
    This test verifies that tanks move correctly based on their
    direction and speed.
    """
    # Create a tank at origin facing north (90 degrees)
    tank = Tank(x=0.0, y=0.0, direction=90.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank forward
    tank.move(forward=True)
    
    # Calculate expected movement (north at 90 degrees)
    import math
    angle_rad = math.radians(90.0)
    expected_dx = math.cos(angle_rad) * 5.0
    expected_dy = math.sin(angle_rad) * 5.0
    
    # Check that the position changed correctly
    assert abs(tank.x - (initial_x + expected_dx)) < 0.001
    assert abs(tank.y - (initial_y + expected_dy)) < 0.001


def test_game_run_method_exists():
    """
    Test that the Game class has a run method.
    
    This test ensures the main interface exists as designed.
    """
    game = Game()
    
    # Check that run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


if __name__ == "__main__":
    # Run the tests directly if this file is executed
    test_runtime_wiring()
    test_core_rule_collision_detection()
    test_core_rule_projectile_movement()
    test_core_rule_tank_movement()
    test_game_run_method_exists()
    print("All tests passed!")