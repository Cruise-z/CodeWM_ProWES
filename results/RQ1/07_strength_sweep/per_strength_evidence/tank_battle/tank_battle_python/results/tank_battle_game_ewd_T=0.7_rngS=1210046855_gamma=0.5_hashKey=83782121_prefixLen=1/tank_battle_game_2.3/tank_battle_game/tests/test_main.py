"""
Protocol test for the tank battle game.

This test ensures the basic runtime wiring works correctly and validates
one small core rule of the game mechanics.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    assert game._projectile is None


def test_tank_movement():
    """Test that the Tank can move correctly."""
    tank = Tank(x=10.0, y=20.0)
    
    # Get initial position
    initial_pos = tank.get_position()
    assert initial_pos == (10.0, 20.0)
    
    # Move the tank
    tank.move(dx=5.0, dy=3.0)
    
    # Check new position
    new_pos = tank.get_position()
    assert new_pos == (15.0, 23.0)


def test_tank_firing():
    """Test that the Tank can fire projectiles correctly."""
    tank = Tank()
    
    # Initially, tank should be able to fire
    assert tank.can_fire(current_time=0)
    
    # Fire a projectile
    projectile = tank.fire(current_time=100)
    
    # Verify that a projectile was created
    assert isinstance(projectile, Projectile)
    assert projectile.get_position() == tank.get_position()
    
    # Verify that tank cannot fire immediately after
    assert not tank.can_fire(current_time=101)


def test_projectile_movement():
    """Test that the Projectile moves correctly."""
    projectile = Projectile(x=0.0, y=0.0)
    
    # Get initial position
    initial_pos = projectile.get_position()
    assert initial_pos == (0.0, 0.0)
    
    # Move the projectile
    projectile.move(dx=1.0, dy=1.0)
    
    # Check new position
    new_pos = projectile.get_position()
    assert new_pos == (5.0, 5.0)  # Default speed is 5.0


def test_collision_detection():
    """Test that the Collision system works correctly."""
    collision = Collision()
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=3.0, y=4.0)  # Distance of 5 units
    
    # Check if collision occurs (distance < threshold of 5)
    result = collision.detect(projectile, tank)
    assert result is True


def test_game_state_update():
    """Test that the State updates correctly."""
    state = State()
    
    # Initialize state
    state.initialize()
    
    # Check initial values
    assert state.get_health() == 100
    assert state.get_score() == 0
    assert state.is_game_over() is False
    
    # Update state
    state.update()
    
    # Check that state remains valid
    assert state.get_health() == 100
    assert state.get_score() == 0
    assert state.is_game_over() is False


def test_game_integration():
    """Integration test to verify basic runtime wiring works."""
    # This test ensures that all components can work together
    game = Game()
    
    # Verify that we can access all components without errors
    assert game._tank is not None
    assert game._projectile is None
    assert game._collision is not None
    assert game._state is not None
    
    # Verify method calls don't raise exceptions
    # Note: This is a basic test - actual game loop execution
    # would require more complex mocking
    assert callable(game.run)


def test_projectile_interaction():
    """Test that projectiles interact with tanks correctly."""
    tank = Tank(x=10.0, y=10.0)
    projectile = Projectile(x=12.0, y=12.0)  # Distance of ~2.8 units
    
    # Interact - should cause damage since distance is less than threshold
    result = projectile.interact(tank)
    
    # Interaction should succeed
    assert result is True
    # Tank should have taken damage
    assert tank.get_health() == 75  # 100 - 25
    # Projectile should no longer be active
    assert projectile.is_active() is False