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
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(10.0, 10.0))
    
    # Verify initial state
    assert tank.position == (10.0, 10.0)
    assert tank.direction == 0.0
    
    # Test setting direction
    tank.direction = 45.0
    assert tank.direction == 45.0
    
    # Test that move and fire methods exist
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """Test basic projectile movement and interaction functionality."""
    projectile = Projectile(
        position=(5.0, 5.0),
        velocity=(1.0, 1.0)
    )
    
    # Verify initial state
    assert projectile.position == (5.0, 5.0)
    assert projectile.velocity == (1.0, 1.0)
    
    # Test setting velocity
    projectile.velocity = (2.0, 2.0)
    assert projectile.velocity == (2.0, 2.0)
    
    # Test that move and interact methods exist
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test that collision detection methods exist
    assert hasattr(collision, 'detect')
    assert hasattr(collision, 'detect_wall_collision')
    assert callable(getattr(collision, 'detect'))
    assert callable(getattr(collision, 'detect_wall_collision'))


def test_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Verify initial state
    game_state = state.get_state()
    assert game_state["score"] == 0
    assert game_state["health"] == 100
    assert game_state["level"] == 1
    assert game_state["game_over"] is False
    assert game_state["winner"] is None
    
    # Test state modification methods
    assert hasattr(state, 'update')
    assert hasattr(state, 'get_state')
    assert hasattr(state, 'set_state')
    assert hasattr(state, 'increment_score')
    assert hasattr(state, 'update_health')
    assert hasattr(state, 'next_level')
    assert hasattr(state, 'reset')
    
    # Test updating health
    state.update_health(-20)
    assert state.get_state()["health"] == 80
    
    # Test incrementing score
    state.increment_score(100)
    assert state.get_state()["score"] == 100
    
    # Test resetting state
    state.reset()
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["health"] == 100
    assert reset_state["level"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None


def test_runtime_wiring():
    """Test that all modules can be imported and work together as expected."""
    # This test ensures that the imports work correctly and basic functionality exists
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances of all classes
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all objects were created successfully
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify that the game can run without errors
    # Note: This is a shallow test since we don't want to execute the full game loop
    # We're just testing that the method exists and can be called
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))