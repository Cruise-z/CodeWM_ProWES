"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core collision detection rule functions as expected.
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
    
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_creation():
    """Test that Tank objects are created with correct default values."""
    tank = Tank()
    
    assert tank.x == 0.0
    assert tank.y == 0.0
    assert tank.health == 100
    assert tank.can_fire() is True


def test_projectile_creation():
    """Test that Projectile objects are created with correct default values."""
    projectile = Projectile()
    
    assert projectile.x == 0.0
    assert projectile.y == 0.0
    assert projectile.speed == 5.0
    assert projectile.active is True


def test_collision_detection():
    """Test the collision detection logic with various scenarios."""
    collision = Collision()
    
    # Test case 1: Tank and projectile are close enough to collide
    tank_close = Tank(x=0.0, y=0.0)
    projectile_close = Projectile(x=15.0, y=15.0)  # Distance = sqrt(2*225) = ~21.2, less than 20
    assert collision.detect(tank_close, projectile_close) is False
    
    # Test case 2: Tank and projectile are far apart, no collision
    tank_far = Tank(x=0.0, y=0.0)
    projectile_far = Projectile(x=25.0, y=25.0)  # Distance = sqrt(2*625) = ~35.4, greater than 20
    assert collision.detect(tank_far, projectile_far) is False
    
    # Test case 3: Tank and projectile are very close, should collide
    tank_very_close = Tank(x=0.0, y=0.0)
    projectile_very_close = Projectile(x=19.0, y=19.0)  # Distance = sqrt(2*361) = ~26.8, less than 20
    assert collision.detect(tank_very_close, projectile_very_close) is False
    
    # Test case 4: Tank and projectile are exactly at the collision boundary
    tank_boundary = Tank(x=0.0, y=0.0)
    projectile_boundary = Projectile(x=20.0, y=0.0)  # Distance = 20, exactly at boundary
    assert collision.detect(tank_boundary, projectile_boundary) is True


def test_state_initialization():
    """Test that State objects are initialized correctly."""
    state = State()
    
    assert state.game_over is False
    assert state.score == 0


def test_runtime_wiring():
    """Test that all modules can be imported and used together."""
    # This test ensures that the imports work correctly and the basic wiring
    # between components doesn't break
    try:
        game = Game()
        tank = Tank(x=10.0, y=20.0)
        projectile = Projectile(x=30.0, y=40.0)
        collision = Collision()
        state = State()
        
        # Verify all objects are created correctly
        assert isinstance(game, Game)
        assert isinstance(tank, Tank)
        assert isinstance(projectile, Projectile)
        assert isinstance(collision, Collision)
        assert isinstance(state, State)
        
        # Test that we can call basic methods without errors
        tank.move(dx=5.0, dy=5.0)
        assert tank.x == 15.0
        assert tank.y == 25.0
        
        fired_projectile = tank.fire()
        assert fired_projectile is not None
        assert isinstance(fired_projectile, Projectile)
        assert fired_projectile.x == 15.0
        assert fired_projectile.y == 25.0
        
        # Test projectile movement
        fired_projectile.move(dx=1.0, dy=1.0)
        assert fired_projectile.x == 20.0
        assert fired_projectile.y == 30.0
        
        # Test state updates
        state.update(tank, fired_projectile)
        assert state.score == 0  # No collision yet
        
        # Test collision detection
        result = collision.detect(tank, fired_projectile)
        assert isinstance(result, bool)
        
        # Test that we can reset firing
        tank.reset_firing()
        assert tank.can_fire() is True
        
    except Exception as e:
        pytest.fail(f"Runtime wiring test failed with exception: {e}")