"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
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
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method():
    """Test that the Game.run() method executes without error."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Verify the return value
    assert result == "Game is running"


def test_tank_movement():
    """Test that the Tank class can move correctly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x, initial_y = tank.get_position()
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Check that position has changed
    new_x, new_y = tank.get_position()
    assert new_x != initial_x or new_y != initial_y


def test_projectile_activation():
    """Test that the Projectile class can be activated correctly."""
    projectile = Projectile()
    
    # Initially, projectile should be inactive
    assert not projectile.is_active()
    
    # Activate the projectile
    projectile.activate()
    
    # Check that it's now active
    assert projectile.is_active()


def test_collision_detection():
    """Test that the Collision class can detect collisions correctly."""
    # Create a tank and projectile at the same position
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.0, y=0.0, direction=0.0)
    
    # Activate the projectile
    projectile.activate()
    
    # Create collision detector
    collision = Collision()
    
    # Detect collision - should return True since they're at the same position
    collision_result = collision.detect(tank, projectile)
    assert collision_result is True


def test_state_update_on_collision():
    """Test that the State class updates correctly when collision is detected."""
    state = State()
    
    # Initial score should be 0
    assert state.get_score() == 0
    
    # Update state with collision detected
    state.update(collision_detected=True)
    
    # Score should have increased by 10
    assert state.get_score() == 10
    
    # Update state with no collision
    state.update(collision_detected=False)
    
    # Score should remain the same
    assert state.get_score() == 10


def test_runtime_wiring():
    """Test that all components work together as expected in the runtime."""
    # Create all components
    tank = Tank(x=1.0, y=1.0, direction=45.0)
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Fire projectile from tank
    fired_projectile = tank.fire(projectile)
    
    # Move projectile
    fired_projectile.move(distance=1.0)
    
    # Check collision
    collision_detected = collision.detect(tank, fired_projectile)
    
    # Update state
    state.update(collision_detected)
    
    # Verify that state was updated correctly
    assert state.get_score() == 10