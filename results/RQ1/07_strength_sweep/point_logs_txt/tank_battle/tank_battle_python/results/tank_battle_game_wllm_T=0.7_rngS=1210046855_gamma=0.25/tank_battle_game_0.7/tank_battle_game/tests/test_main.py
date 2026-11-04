"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as required by the protocol.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=10.0, y=20.0)
    assert tank.x == 10.0
    assert tank.y == 20.0
    
    tank.move(dx=5.0, dy=3.0)
    assert tank.x == 15.0
    assert tank.y == 23.0


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(x=0.0, y=0.0, velocity_x=10.0, velocity_y=5.0)
    assert projectile.x == 0.0
    assert projectile.y == 0.0
    assert projectile.velocity_x == 10.0
    assert projectile.velocity_y == 5.0
    
    projectile.move()
    assert projectile.x == 10.0
    assert projectile.y == 5.0


def test_collision_detection():
    """Test basic collision detection logic."""
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=5.0, y=5.0, velocity_x=0.0, velocity_y=0.0)
    projectile.active = True
    
    collision_system = Collision()
    result = collision_system.detect(tank, [projectile])
    
    # Should detect collision since distance is sqrt(50) < 10
    assert result is not None
    assert len(result) == 1
    assert result[0] == (0, 0)


def test_game_state_update():
    """Test basic game state update functionality."""
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=5.0, y=5.0, velocity_x=0.0, velocity_y=0.0)
    projectile.active = True
    
    collision_system = Collision()
    collisions = collision_system.detect(tank, [projectile])
    
    state = State()
    assert state.score == 0
    assert state.round_number == 1
    
    state.update(tank, [projectile], collisions)
    
    # Score should increase by 100 for one collision
    assert state.score == 100
    assert state.round_number == 2


def test_runtime_wiring():
    """Test that the main runtime components can be wired together correctly."""
    # This test ensures that all the modules can be imported and used together
    # as expected by the protocol
    
    # Import and create all components
    game = Game()
    
    # Verify that all components are properly instantiated
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that the components have expected methods
    assert callable(getattr(game._tank, 'move', None))
    assert callable(getattr(game._tank, 'fire', None))
    assert callable(getattr(game._projectile, 'move', None))
    assert callable(getattr(game._projectile, 'interact', None))
    assert callable(getattr(game._collision, 'detect', None))
    assert callable(getattr(game._state, 'update', None))