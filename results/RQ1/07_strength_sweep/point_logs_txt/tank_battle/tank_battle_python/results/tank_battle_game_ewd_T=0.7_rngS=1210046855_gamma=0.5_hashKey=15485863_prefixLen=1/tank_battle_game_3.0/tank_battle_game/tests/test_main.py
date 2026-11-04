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
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, type(None))  # Should be None initially
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Store original position
    original_y = tank.y
    
    # Move the tank
    tank.move(distance=5.0)
    
    # Verify movement occurred
    assert tank.y == original_y + 5.0
    assert tank.x == 10.0  # X should remain unchanged
    assert tank.direction == 45.0  # Direction should remain unchanged


def test_tank_firing():
    """Test that tank can fire a projectile."""
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Fire projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert isinstance(projectile, Projectile)
    assert projectile.x == 10.0
    assert projectile.y == 20.0
    assert projectile.direction == 45.0


def test_projectile_movement():
    """Test basic projectile movement."""
    projectile = Projectile(x=10.0, y=20.0, direction=0.0, speed=5.0)
    
    # Store original position
    original_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify movement occurred
    assert projectile.y == original_y + 5.0
    assert projectile.x == 10.0  # X should remain unchanged
    assert projectile.speed == 5.0  # Speed should remain unchanged


def test_collision_detection():
    """Test basic collision detection functionality."""
    tank = Tank(x=10.0, y=10.0, direction=0.0)
    projectile = Projectile(x=10.0, y=10.0, direction=0.0, speed=5.0)
    
    collision = Collision()
    
    # Test collision when objects are at the same position
    result = collision.detect(tank, projectile)
    
    # Should detect collision since they're at the same position
    assert result is True


def test_game_state_update():
    """Test that game state can be updated."""
    state = State()
    
    # Store original score
    original_score = state.get_score()
    
    # Update state
    state.update()
    
    # Verify score increased
    assert state.get_score() == original_score + 10


def test_runtime_wiring():
    """Test that all components can work together as expected."""
    # Create game instance
    game = Game()
    
    # Run one iteration of the game loop
    # This tests the integration between all components
    game.run()
    
    # Verify that components were accessed correctly
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Projectile might be None or created, but shouldn't cause errors
    assert game.projectile is None or isinstance(game.projectile, Projectile)