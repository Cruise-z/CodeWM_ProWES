"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule from the game logic.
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
    tank = Tank(position=(1.0, 1.0), direction=45.0)
    
    # Verify initial state
    assert tank.position == (1.0, 1.0)
    assert tank.direction == 45.0
    
    # Test that move and fire methods exist
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """Test basic projectile movement and interaction functionality."""
    projectile = Projectile(position=(2.0, 2.0), direction=90.0, speed=2.0)
    
    # Verify initial state
    assert projectile.position == (2.0, 2.0)
    assert projectile.direction == 90.0
    assert projectile.speed == 2.0
    
    # Test that move and interact methods exist
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    
    collision = Collision()
    
    # Verify initial state
    assert len(collision.collisions) == 0
    
    # Test collision detection
    result = collision.detect(tank, projectile)
    
    # With collision radius of 1.0, these positions should collide
    assert result is True
    assert len(collision.collisions) == 1
    
    # Test clearing collisions
    collision.clear_collisions()
    assert len(collision.collisions) == 0


def test_game_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Verify initial state
    game_state = state.get_state()
    assert game_state["score"] == 0
    assert game_state["lives"] == 3
    assert game_state["level"] == 1
    assert game_state["game_over"] is False
    assert game_state["winner"] is None
    
    # Test updating state
    new_state = {"score": 100, "lives": 2}
    state.set_state(new_state)
    
    updated_state = state.get_state()
    assert updated_state["score"] == 100
    assert updated_state["lives"] == 2
    
    # Test score incrementing
    state.increment_score(50)
    assert state.get_state()["score"] == 150
    
    # Test life decrementing
    state.decrement_lives()
    assert state.get_state()["lives"] == 1
    
    # Test game over condition
    state.decrement_lives()
    state.decrement_lives()  # This should trigger game over
    assert state.get_state()["game_over"] is True
    assert state.get_state()["winner"] == "enemy"
    
    # Test level advancement
    state.next_level()
    assert state.get_state()["level"] == 2


def test_runtime_wiring():
    """Test that all modules can be imported and work together as expected."""
    # Import all modules to ensure they can be imported without errors
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances to verify they work together
    game = Game()
    
    # Verify that we can call run without errors (even though it's stubbed)
    try:
        game.run()
        run_success = True
    except Exception:
        run_success = False
    
    assert run_success is True