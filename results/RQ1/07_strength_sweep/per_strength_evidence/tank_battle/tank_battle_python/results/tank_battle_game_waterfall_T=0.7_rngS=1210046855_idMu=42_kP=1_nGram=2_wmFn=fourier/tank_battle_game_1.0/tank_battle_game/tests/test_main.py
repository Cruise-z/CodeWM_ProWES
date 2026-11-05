"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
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
    
    # Check that all required components are created
    assert game.tank is not None
    assert isinstance(game.tank, Tank)
    
    assert game.projectile is not None
    assert isinstance(game.projectile, Projectile)
    
    assert game.collision is not None
    assert isinstance(game.collision, Collision)
    
    assert game.state is not None
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=100.0, y=100.0, direction=0.0)
    
    # Test moving
    tank.move(10.0, 10.0)
    assert tank.x == 110.0
    assert tank.y == 110.0
    
    # Test turning
    tank.turn(45.0)
    assert tank.direction == 45.0


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(x=100.0, y=100.0, direction=0.0, speed=10.0)
    
    # Test activation and movement
    projectile.activate(100.0, 100.0, 0.0)
    assert projectile.active is True
    
    # Move projectile
    projectile.move()
    # Since direction is 0, it should move right (positive x)
    assert projectile.x == 110.0
    assert projectile.y == 100.0


def test_collision_detection():
    """Test basic collision detection functionality."""
    tank = Tank(x=100.0, y=100.0)
    projectile = Projectile(x=115.0, y=100.0, direction=0.0, speed=10.0)
    
    # Activate projectile
    projectile.activate(115.0, 100.0, 0.0)
    
    collision = Collision()
    
    # Test collision detection
    result = collision.detect_tank_projectile_collision(tank, projectile)
    assert result is True  # Should collide since distance is 15, tank radius is 20


def test_game_state_update():
    """Test basic game state update functionality."""
    state = State()
    
    # Test initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    assert initial_state["tanks"] == 0
    assert initial_state["projectiles"] == 0
    
    # Test adding a tank
    tank = Tank(x=100.0, y=100.0)
    state.add_tank("tank1", tank)
    
    updated_state = state.get_state()
    assert updated_state["tanks"] == 1
    
    # Test adding a projectile
    projectile = Projectile(x=100.0, y=100.0, direction=0.0)
    state.add_projectile("proj1", projectile)
    
    updated_state = state.get_state()
    assert updated_state["projectiles"] == 1


def test_runtime_wiring():
    """Test that the main runtime components can be wired together."""
    # This test ensures that all the modules can be imported and used together
    # as expected in the runtime environment
    
    # Import all modules
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all instances were created
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify they have the correct methods
    assert hasattr(game, 'run')
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert hasattr(collision, 'detect_tank_projectile_collision')
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_state')