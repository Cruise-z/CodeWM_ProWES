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
    """Test that the Game class initializes correctly."""
    game = Game()
    
    # Verify all components are properly initialized
    assert isinstance(game._tank, Tank)
    assert game._projectile is None
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank(x=1.0, y=1.0)
    
    # Store initial position
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Verify position changed
    assert tank._y == initial_y + 1


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank(x=5.0, y=5.0)
    
    # Fire projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert isinstance(projectile, Projectile)
    assert projectile._x == 5.0
    assert projectile._y == 5.0
    assert projectile._direction == 0.0
    
    # Verify tank cannot fire again immediately
    assert not tank.can_fire()


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile(x=1.0, y=1.0)
    
    # Store initial position
    initial_y = projectile._y
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed
    assert projectile._y == initial_y + 1


def test_collision_detection():
    """Test that Collision can detect collisions."""
    tank = Tank(x=1.0, y=1.0)
    projectile = Projectile(x=1.0, y=1.0)
    
    collision = Collision()
    
    # Verify collision detected
    result = collision.detect(tank, projectile)
    assert result is True


def test_state_update():
    """Test that State can update based on collision."""
    state = State()
    
    # Initial score should be 0
    assert state.get_score() == 0
    
    # Update state with collision
    state.update(True)
    
    # Score should be incremented
    assert state.get_score() == 1
    
    # Update state without collision
    state.update(False)
    
    # Score should remain the same
    assert state.get_score() == 1


def test_game_run_integration():
    """Test that the Game can run through one cycle."""
    game = Game()
    
    # Run one cycle of the game
    # Note: This test doesn't actually execute the full game loop
    # but verifies the integration of components
    assert isinstance(game._tank, Tank)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Test that tank can fire (this is a basic integration test)
    projectile = game._tank.fire()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Test that we can move tank
    game._tank.move()
    assert game._tank._y == 1.0
    
    # Test that we can move projectile
    projectile.move()
    assert projectile._y == 1.0