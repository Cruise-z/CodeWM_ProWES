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
    Test that the main game components can be instantiated and wired together.
    
    This test verifies the basic runtime setup by creating instances of
    all core game components and ensuring they can be initialized without errors.
    """
    # Create all game components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all components were created successfully
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    assert isinstance(game, Game)
    
    # Verify game components are properly linked
    assert game.tank is tank
    assert game.collision is collision
    assert game.state is state


def test_collision_detection_rule() -> None:
    """
    Test the core collision detection rule.
    
    This test validates that the collision detection logic works correctly
    by checking if two objects that are close enough collide.
    """
    # Create a tank at position (0, 0)
    tank = Tank(x=0.0, y=0.0)
    
    # Create a projectile at position (5, 5) - within collision radius
    projectile = Projectile(x=5.0, y=5.0)
    
    # Create collision detector
    collision_detector = Collision()
    
    # Check for collision - should detect a collision since distance is sqrt(50) ~ 7.07
    # which is less than default collision radius of 10.0
    result = collision_detector.detect(tank, projectile)
    
    # Verify collision was detected
    assert result is not None
    assert result[0] is tank
    assert result[1] is projectile
    
    # Create another projectile further away - should not collide
    distant_projectile = Projectile(x=15.0, y=15.0)
    result = collision_detector.detect(tank, distant_projectile)
    
    # Verify no collision detected
    assert result is None


def test_game_state_update_rule() -> None:
    """
    Test the core game state update rule.
    
    This test validates that game state updates correctly when a collision occurs.
    """
    # Create game components
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=5.0, y=5.0, damage=25)
    collision_detector = Collision()
    state = State()
    
    # Simulate a collision
    collision_result = collision_detector.detect(tank, projectile)
    
    # Update game state with collision
    state.update(collision_result)
    
    # Verify game state was updated correctly
    assert state.score == 25  # Score should increase by projectile damage
    assert state.game_over is True  # Game should end after one hit
    
    # Test state update without collision
    new_state = State()
    new_state.update()  # No collision passed
    
    # Verify state remains unchanged
    assert new_state.score == 0
    assert new_state.game_over is False


def test_tank_firing_behavior() -> None:
    """
    Test that tank firing behavior works as expected.
    
    This test ensures that tanks can fire projectiles correctly.
    """
    # Create tank
    tank = Tank(x=10.0, y=10.0)
    
    # Fire projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Verify projectile starts at tank's position
    assert projectile.x == 10.0
    assert projectile.y == 10.0
    
    # Verify default projectile properties
    assert projectile.velocity_x == 0.0
    assert projectile.velocity_y == 0.0
    assert projectile.damage == 25


def test_projectile_movement() -> None:
    """
    Test projectile movement functionality.
    
    This test ensures that projectiles move correctly according to their velocity.
    """
    # Create projectile with velocity
    projectile = Projectile(x=0.0, y=0.0, velocity_x=5.0, velocity_y=3.0)
    
    # Move projectile
    projectile.move()
    
    # Verify position changed according to velocity
    assert projectile.x == 5.0
    assert projectile.y == 3.0
    
    # Move again
    projectile.move()
    
    # Verify position changed again
    assert projectile.x == 10.0
    assert projectile.y == 6.0