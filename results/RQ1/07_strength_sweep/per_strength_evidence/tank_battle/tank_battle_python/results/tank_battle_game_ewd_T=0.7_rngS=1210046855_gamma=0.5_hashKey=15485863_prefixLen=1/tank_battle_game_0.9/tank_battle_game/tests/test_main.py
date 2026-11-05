"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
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
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert game._projectile is None
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Verify that the tank moved
    assert tank._y == initial_y + 1


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Fire the tank
    projectile = tank.fire()
    
    # Verify that a projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile._x == 10.0
    assert projectile._y == 20.0
    assert projectile._direction == 45.0
    
    # Verify that the tank cannot fire again until reset
    assert not tank.can_fire()


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile(x=5.0, y=5.0, direction=0.0)
    
    # Store initial position
    initial_y = projectile._y
    
    # Move the projectile
    projectile.move()
    
    # Verify that the projectile moved
    assert projectile._y == initial_y + 1


def test_collision_detection():
    """Test that the Collision can detect simple collisions."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.0, y=0.0, direction=0.0)
    
    collision = Collision()
    
    # Detect collision
    result = collision.detect(tank, projectile)
    
    # Verify that collision was detected
    assert result is True


def test_game_state_update():
    """Test that the State can update based on collision results."""
    state = State()
    
    # Initial state
    assert state.get_score() == 0
    assert state.is_game_over() is False
    
    # Update with collision
    state.update(True)
    
    # Verify score increased
    assert state.get_score() == 10
    
    # Update with no collision
    state.update(False)
    
    # Score should remain the same
    assert state.get_score() == 10
    
    # Update with None (invalid input)
    state.update(None)
    
    # Score should still remain the same
    assert state.get_score() == 10


def test_runtime_wiring():
    """Test that the main components can work together."""
    # Create game instance
    game = Game()
    
    # Run one iteration of the game loop
    # This tests the integration between all components
    game.run()
    
    # Verify that the tank moved
    assert game._tank._y == 1
    
    # Verify that the projectile was created if tank could fire
    # (In this simple case, tank can fire, so projectile should be created)
    if game._projectile is not None:
        # Verify projectile properties
        assert game._projectile._x == 0.0
        assert game._projectile._y == 1.0  # Should have moved once
        assert game._projectile._direction == 0.0
    
    # Verify that state was updated (even if no collision in this simple case)
    assert game._state.get_score() >= 0