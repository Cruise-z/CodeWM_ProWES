"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule from the game logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring() -> None:
    """
    Test that the main components can be imported and instantiated.
    
    This test verifies the basic runtime wiring by ensuring all
    required classes can be imported and instantiated without errors.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test that we can instantiate the main game class
    game = Game()
    
    # Verify that game components were initialized correctly
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_core_rule_collision_detection() -> None:
    """
    Test a small core rule: projectile collision detection.
    
    This test verifies that the collision detection logic works correctly
    for a projectile that goes out of bounds.
    """
    # Create a collision detector
    collision = Collision()
    
    # Create a projectile that is out of bounds
    projectile = Projectile(x=-1.0, y=50.0)  # X is negative, should trigger collision
    
    # Check if collision is detected
    result = collision.detect(projectile)
    
    # Verify collision was detected
    assert result is True
    
    # Create another projectile within bounds
    safe_projectile = Projectile(x=50.0, y=50.0)
    
    # Check that no collision is detected for valid projectile
    result_safe = collision.detect(safe_projectile)
    
    # Verify no collision for valid projectile
    assert result_safe is False


def test_core_rule_tank_firing() -> None:
    """
    Test a small core rule: tank firing mechanics.
    
    This test verifies that the tank can fire projectiles correctly
    and respects the cooldown period.
    """
    # Create a tank
    tank = Tank(x=10.0, y=10.0)
    
    # First fire should work
    projectile = tank.fire(0.0)
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile.x == 10.0
    assert projectile.y == 10.0
    
    # Second fire within cooldown should not work
    second_projectile = tank.fire(0.1)  # Within 0.5s cooldown
    assert second_projectile is None
    
    # Third fire after cooldown should work
    third_projectile = tank.fire(0.7)  # After 0.5s cooldown
    assert third_projectile is not None
    assert isinstance(third_projectile, Projectile)
    assert third_projectile.x == 10.0
    assert third_projectile.y == 10.0