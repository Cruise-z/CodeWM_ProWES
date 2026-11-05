"""
Protocol test for the tank battle game.

This module contains the protocol-level test that verifies the basic runtime
wiring and one small core rule of the tank battle game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized successfully."""
    game = Game()
    
    # Verify all required components are initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify position changed
    assert tank.x != initial_x or tank.y != initial_y


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify a projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Verify tank cannot fire again immediately
    assert not tank.can_fire()


def test_projectile_movement():
    """Test that the Projectile class can move properly."""
    projectile = Projectile(0.0, 0.0, 1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed
    assert projectile.x != initial_x or projectile.y != initial_y


def test_collision_detection():
    """Test that the Collision class can detect collisions properly."""
    tank = Tank()
    projectile = Projectile(tank.x, tank.y, 1.0)
    
    # Create collision detector
    collision = Collision()
    
    # Verify collision detected when tank and projectile are at same position
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_state_updates():
    """Test that the State class can update score correctly."""
    state = State()
    
    # Initialize state
    state.initialize()
    
    # Verify initial score
    assert state.score == 0
    
    # Update score
    state.update_score()
    
    # Verify score increased
    assert state.score == 1


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a minimal game."""
    # This test ensures that all the modules can be imported and connected
    # as expected in the runtime environment
    
    # Import all necessary modules
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Verify all classes can be instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile(0.0, 0.0, 1.0)
    collision = Collision()
    state = State()
    
    # Verify all instances are correct types
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify basic functionality
    assert tank.can_fire() is True
    assert state.is_game_over() is False