"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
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
    """Test that Tank can move and fire."""
    tank = Tank()
    
    # Verify that tank has move and fire methods
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    assert callable(getattr(tank, 'move'))
    assert callable(getattr(tank, 'fire'))


def test_projectile_movement_and_interaction():
    """Test that Projectile can move and interact."""
    projectile = Projectile()
    
    # Verify that projectile has move and interact methods
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    assert callable(getattr(projectile, 'move'))
    assert callable(getattr(projectile, 'interact'))


def test_collision_detection():
    """Test that Collision can detect collisions."""
    collision = Collision()
    
    # Verify that collision has detect method
    assert hasattr(collision, 'detect')
    assert callable(getattr(collision, 'detect'))


def test_state_management():
    """Test that State can update game state."""
    state = State()
    
    # Verify that state has update method
    assert hasattr(state, 'update')
    assert callable(getattr(state, 'update'))


def test_game_loop_integration():
    """Test that the game loop integrates components correctly."""
    game = Game()
    
    # Verify that all components are properly connected
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None


def test_basic_runtime_wiring():
    """Test basic runtime wiring by running the game initialization."""
    # This test ensures that the basic imports and module structure work
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances to verify everything works together
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Basic assertions to ensure proper instantiation
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    assert isinstance(game, Game)
    
    # Verify that the game components are correctly assigned
    assert game._tank is tank
    assert game._projectile is projectile
    assert game._collision is collision
    assert game._state is state


def test_core_rule_simple_collision_detection():
    """Test one small core rule: collision detection returns boolean."""
    collision = Collision()
    
    # Test that collision detection returns a boolean value
    result = collision.detect()
    assert isinstance(result, bool)
    
    # In the current implementation, it should return False
    assert result is False