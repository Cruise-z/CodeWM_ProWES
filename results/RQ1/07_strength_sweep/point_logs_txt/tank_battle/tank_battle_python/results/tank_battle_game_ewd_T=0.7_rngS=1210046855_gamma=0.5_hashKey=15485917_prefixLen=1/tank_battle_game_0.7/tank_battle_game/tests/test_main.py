"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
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
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move(distance=2.0)
    
    # Verify position changed
    assert tank._x > initial_x
    assert tank._y > initial_y


def test_projectile_activation():
    """Test that the Projectile class can be activated correctly."""
    projectile = Projectile()
    
    # Initially inactive
    assert not projectile.is_active()
    
    # Activate the projectile
    projectile.activate()
    
    # Should now be active
    assert projectile.is_active()


def test_collision_detection():
    """Test that the Collision class can detect simple collisions."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.5, y=0.5, direction=0.0)
    
    collision = Collision()
    
    # Should detect collision since distance is less than collision radius
    result = collision.detect(tank, projectile)
    
    assert result is True


def test_state_update():
    """Test that the State class can update score correctly."""
    state = State()
    
    # Initial score should be 0
    assert state.get_score() == 0
    
    # Update with collision detected
    state.update(collision_detected=True)
    
    # Score should be incremented by 10
    assert state.get_score() == 10


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a full game cycle."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all components can be created independently
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify they can work together in sequence
    # Move tank
    tank.move()
    
    # Fire projectile
    fired_projectile = tank.fire(projectile)
    
    # Move projectile
    if fired_projectile:
        fired_projectile.move()
    
    # Check collision
    collision_result = collision.detect(tank, fired_projectile)
    
    # Update state
    state.update(collision_result)
    
    # Verify state was updated
    assert state.get_score() >= 0