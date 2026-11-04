"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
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
    assert game._projectile is None
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank can move without errors."""
    tank = Tank()
    
    # Movement should not raise any exceptions
    tank.move()


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank()
    
    # Initially, tank should not be firing
    assert not tank.should_fire()
    
    # Set firing state and verify
    tank.set_firing_state(True)
    assert tank.should_fire()
    
    # Fire should return a projectile
    projectile = tank.fire()
    assert isinstance(projectile, Projectile)
    
    # After firing, projectile should be created at tank's position
    tank_x, tank_y = tank.get_position()
    proj_x, proj_y = projectile.get_position()
    assert proj_x == tank_x
    assert proj_y == tank_y


def test_projectile_movement():
    """Test that the Projectile can move without errors."""
    projectile = Projectile(0.0, 0.0)
    
    # Movement should not raise any exceptions
    projectile.move()


def test_projectile_interaction():
    """Test that the Projectile can interact without errors."""
    projectile = Projectile(0.0, 0.0)
    
    # Interaction should not raise any exceptions
    projectile.interact()


def test_collision_detection():
    """Test that Collision can detect collisions between objects."""
    collision = Collision()
    
    # Create a tank and projectile at the same position
    tank = Tank()
    tank.set_position(0.0, 0.0)
    projectile = Projectile(0.0, 0.0)
    
    # Collision should be detected since they're at the same position
    assert collision.detect(projectile, tank)
    
    # Move projectile away and test again
    projectile.set_position(20.0, 0.0)
    # Collision should not be detected since they're too far apart
    assert not collision.detect(projectile, tank)


def test_game_state_management():
    """Test that State can manage game state correctly."""
    state = State()
    
    # Initialize the state
    state.initialize()
    
    # Check initial state
    assert not state.is_game_over()
    assert state.get_score() == 0
    
    # Update state
    state.update()
    assert state.get_score() == 10
    
    # Finalize state
    state.finalize()
    assert state.is_game_over()