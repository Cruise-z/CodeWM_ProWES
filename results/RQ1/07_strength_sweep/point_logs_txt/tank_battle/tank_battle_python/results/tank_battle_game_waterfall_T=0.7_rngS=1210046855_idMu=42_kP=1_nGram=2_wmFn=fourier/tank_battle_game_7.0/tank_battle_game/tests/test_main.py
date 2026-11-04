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
    Test that the main components can be instantiated and wired together properly.
    
    This test verifies the basic runtime setup by creating instances of all
    major game components and ensuring they can be initialized without errors.
    """
    # Test that we can create a Game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, type(None))  # Should be None initially
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Verify default values
    assert game.tank.health == 100
    assert game.tank.x == 0.0
    assert game.tank.y == 0.0
    assert game.state.get_score() == 0
    assert not game.state.is_game_over()


def test_core_rule_collision_detection() -> None:
    """
    Test one small core rule: projectile collision detection.
    
    This test focuses on the collision detection logic by creating
    a projectile and verifying that it gets detected as colliding
    when it moves out of bounds.
    """
    # Create a collision detector
    collision = Collision()
    
    # Create a projectile that will definitely collide (out of bounds)
    projectile = Projectile(x=-1.0, y=50.0)  # X position is negative, should trigger collision
    
    # Check if collision is detected
    assert collision.detect(projectile) is True
    
    # Create another projectile that should not collide yet
    safe_projectile = Projectile(x=50.0, y=50.0)  # Within bounds
    
    # Check that no collision is detected for safe projectile
    assert collision.detect(safe_projectile) is False


def test_core_rule_tank_firing() -> None:
    """
    Test one small core rule: tank firing mechanics.
    
    This test verifies that a tank can fire projectiles according to cooldown rules.
    """
    # Create a tank
    tank = Tank()
    
    # First fire should work immediately
    projectile = tank.fire(0.0)
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Second fire within cooldown should not work
    projectile2 = tank.fire(0.1)  # Way before cooldown period
    assert projectile2 is None
    
    # Fire after cooldown should work
    projectile3 = tank.fire(0.6)  # After 0.5 second cooldown
    assert projectile3 is not None
    assert isinstance(projectile3, Projectile)