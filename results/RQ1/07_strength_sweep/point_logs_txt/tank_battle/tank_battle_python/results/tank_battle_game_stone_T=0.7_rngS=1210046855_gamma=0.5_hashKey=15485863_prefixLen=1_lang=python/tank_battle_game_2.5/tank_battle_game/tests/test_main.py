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
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank(x=10.0, y=20.0)
    
    # Store initial position
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify position changed
    assert tank.y == initial_y + 1.0


def test_tank_firing():
    """Test that the Tank can fire a projectile."""
    tank = Tank(x=5.0, y=15.0)
    
    # Fire projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile.x == 5.0
    assert projectile.y == 15.0
    assert projectile.direction == 0.0


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile(x=10.0, y=20.0)
    
    # Store initial position
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed
    assert projectile.y == initial_y + projectile.speed


def test_collision_detection():
    """Test that Collision can detect collisions."""
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=3.0, y=4.0)  # Distance of 5 units
    
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(tank, projectile)
    
    # Should collide since distance is exactly 5, which is within threshold of 5
    assert result is True


def test_game_state_update():
    """Test that State can update game state."""
    state = State()
    
    # Store initial values
    initial_round = state.round
    initial_projectiles = state.projectiles_fired
    
    # Update state
    state.update()
    
    # Verify state was updated
    assert state.round == initial_round + 1
    assert state.projectiles_fired == 0


def test_runtime_wiring():
    """Test basic runtime wiring of all components."""
    # This test ensures all modules can be imported and used together
    game = Game()
    
    # These calls should not raise exceptions
    game.tank.move()
    game.tank.fire()
    if game.projectile:
        game.projectile.move()
        game.projectile.interact()
    
    game.collision.detect(game.tank, game.projectile)
    game.state.update()
    
    # If we get here without exceptions, the wiring works
    assert True